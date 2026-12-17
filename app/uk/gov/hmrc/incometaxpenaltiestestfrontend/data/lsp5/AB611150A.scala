/*
 * Copyright 2025 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.incometaxpenaltiestestfrontend.data.lsp5

import uk.gov.hmrc.incometaxpenaltiestestfrontend.data.{LateSubmissionPenaltyDetails, UserDetailsData}
import uk.gov.hmrc.incometaxpenaltiestestfrontend.models.ReportingPeriod
import uk.gov.hmrc.incometaxpenaltiestestfrontend.models.complianceData.CompliancePayload
import uk.gov.hmrc.incometaxpenaltiestestfrontend.models.hip.penaltyDetails.{AppealInformation, LSP, LSPDetails, LSPSummary}

object AB611150A extends UserDetailsData {

  val lspSummary = LSPSummary(
    activePenaltyPoints = 5,
    pocAchievementDate = Some("2029-01-31")
  )

  val lspPenalty1a: LSPDetails = LateSubmissionPenaltyDetails.dueOrOverdue(
      ReportingPeriod(2027, Some(3), true),
      penaltyOrder = "6",
      addAdditionalIncomeSource = true)
    .withPenaltyCategory("T")
    .withPenaltyNumber("005000001084")

  val lspPenalty1b: LSPDetails = LateSubmissionPenaltyDetails.paid(
      ReportingPeriod(2027, None),
      penaltyOrder = "5",
      addAdditionalIncomeSource = true)
    .withPenaltyCategory("T")
    .withPenaltyNumber("005000001085")

  val lspPenalty2: LSPDetails = LateSubmissionPenaltyDetails.paid(
      ReportingPeriod(2027, Some(2), true),
      penaltyOrder = "4",
      addAdditionalIncomeSource = true)
    .withPenaltyCategory("T")
    .withAppealInformation(AppealInformation.create("Rejected", "First"))
    .withPenaltyNumber("005000001030")

  val lspPenalty3: LSPDetails = LateSubmissionPenaltyDetails.active(
      ReportingPeriod(2027, Some(1), true),
      penaltyOrder = "3",
      addAdditionalIncomeSource = true)
    .withPenaltyNumber("005000001099")

  val lspPenalty4: LSPDetails = LateSubmissionPenaltyDetails.active(
      ReportingPeriod(2027, Some(0), true),
      penaltyOrder = "2",
      addAdditionalIncomeSource = true)
    .withPenaltyNumber("005000001024")

  val lspPenalty5: LSPDetails = LateSubmissionPenaltyDetails.active(
      ReportingPeriod(2026, Some(3), true),
      returnSubmitted = true,
      addAdditionalIncomeSource = true)
    .withPenaltyNumber("005000001065")

  override val lsp: Option[LSP] = Some(LSP(
    lspSummary = lspSummary,
    lspDetails = Seq(lspPenalty1a, lspPenalty1b, lspPenalty2,
      lspPenalty3, lspPenalty4, lspPenalty5)
  ))

  override def optComplianceData: Option[CompliancePayload] = Some(
    CompliancePayload.apply(nino)
      .withObligationDetail(ReportingPeriod(2028, None), false)
      .withObligationDetail(ReportingPeriod(2028, Some(2)), false)
      .withObligationDetail(ReportingPeriod(2028, Some(1)), false)
      .withObligationDetail(ReportingPeriod(2028, Some(0)), false)
      .withObligationDetail(ReportingPeriod(2027, Some(3)), false)
      .withObligationDetail(ReportingPeriod(2027, None), true)
      .withObligationDetail(ReportingPeriod(2027, Some(2)), true)
      .withObligationDetail(ReportingPeriod(2027, Some(1)), false)
      .withObligationDetail(ReportingPeriod(2027, Some(0)), false)
      .withObligationDetail(ReportingPeriod(2026, Some(3)), true)
  )

  override val nino: String = "AB611150A"
  override val description: String = "LSP6 - 6 points latest quarter due"
  override val timemachineDate: String = "28/02/2028"
  override val descriptionOverdue: Option[String] = Some("LSP6 - 6 points latest quarter overdue")
  override val timeMachineDateOverdue: Option[String] = Some("30/04/2028")
  override val mtdItId: String = "XTIT12345511150"
  override val utr: String = "0000511150"
}
