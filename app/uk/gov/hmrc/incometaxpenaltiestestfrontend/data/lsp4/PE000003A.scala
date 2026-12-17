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

package uk.gov.hmrc.incometaxpenaltiestestfrontend.data.lsp4

import uk.gov.hmrc.incometaxpenaltiestestfrontend.data.{LateSubmissionPenaltyDetails, UserDetailsData}
import uk.gov.hmrc.incometaxpenaltiestestfrontend.models.ReportingPeriod
import uk.gov.hmrc.incometaxpenaltiestestfrontend.models.complianceData.CompliancePayload
import uk.gov.hmrc.incometaxpenaltiestestfrontend.models.hip.penaltyDetails.{BreathingSpace, LSP, LSPDetails, LSPSummary}

object PE000003A extends UserDetailsData {

  val lspSummary = LSPSummary(
    activePenaltyPoints = 4,
    pocAchievementDate = Some("2028-08-07")
  )

  val lspPenalty1: LSPDetails = LateSubmissionPenaltyDetails.dueOrOverdue(
      ReportingPeriod(2027, Some(1), true),
      penaltyOrder = "4",
      returnSubmitted = true
    ).withPenaltyCategory("T")
    .withPenaltyNumber("005000001037")

  val lspPenalty2: LSPDetails = LateSubmissionPenaltyDetails.active(
      ReportingPeriod(2027, Some(0), true),
      penaltyOrder = "3",
      returnSubmitted = true
    )
    .withPenaltyNumber("005000001068")

  val lspPenalty3: LSPDetails = LateSubmissionPenaltyDetails.active(
      ReportingPeriod(2026, Some(3), true),
      penaltyOrder = "2"
    )
    .withPenaltyNumber("005000001022")

  val lspPenalty4: LSPDetails = LateSubmissionPenaltyDetails.active(
      ReportingPeriod(2026, None),
      returnSubmitted = true
    )
    .withPenaltyNumber("005000001075")

  override val lsp: Option[LSP] = Some(LSP(
    lspSummary = lspSummary,
    lspDetails = Seq(lspPenalty1, lspPenalty2, lspPenalty3, lspPenalty4)
  ))

  override val breathingSpace: Option[Seq[BreathingSpace]] = Some(Seq(
    BreathingSpace(
      bsStartDate = "2027-08-30",
      bsEndDate = "2028-08-30"
    )
  ))

  override def optComplianceData: Option[CompliancePayload] = Some(
    CompliancePayload.apply(nino)
      .withObligationDetail(ReportingPeriod(2028, Some(1)), false)
      .withObligationDetail(ReportingPeriod(2028, Some(0)), false)
      .withObligationDetail(ReportingPeriod(2027, Some(3)), false)
      .withObligationDetail(ReportingPeriod(2027, None), true)
      .withObligationDetail(ReportingPeriod(2027, Some(2)), false)
      .withObligationDetail(ReportingPeriod(2027, Some(1)), true)
      .withObligationDetail(ReportingPeriod(2027, Some(0)), true)
      .withObligationDetail(ReportingPeriod(2026, Some(3)), false)
      .withObligationDetail(ReportingPeriod(2026, None), true)
  )

  override val nino: String = "PE000003A"
  override val mtdItId: String = "XTIT12345678913"
  override val utr: String = "1000078913"
  override val description: String = "Breathing Space - 4 LSPs - (1 LSP DUE, 3 LSP ACTIVE)"
  override val timemachineDate: String = "16/09/2027"
}
