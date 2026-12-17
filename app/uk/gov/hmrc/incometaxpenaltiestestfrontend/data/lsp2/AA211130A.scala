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

package uk.gov.hmrc.incometaxpenaltiestestfrontend.data.lsp2

import uk.gov.hmrc.incometaxpenaltiestestfrontend.data.{LateSubmissionPenaltyDetails, UserDetailsData}
import uk.gov.hmrc.incometaxpenaltiestestfrontend.models.ReportingPeriod
import uk.gov.hmrc.incometaxpenaltiestestfrontend.models.complianceData.CompliancePayload
import uk.gov.hmrc.incometaxpenaltiestestfrontend.models.hip.penaltyDetails.{AppealInformation, LSP, LSPDetails, LSPSummary}

object AA211130A extends UserDetailsData {

  val lspSummary = LSPSummary(
    activePenaltyPoints = 2,
    inactivePenaltyPoints = 1
  )

  val appealInformation = AppealInformation.create("Rejected", "First")

  val lspPenalty1: LSPDetails = LateSubmissionPenaltyDetails.active(
      ReportingPeriod(2027, Some(2), true),
      penaltyOrder = "3",
      returnSubmitted = true,
      addAdditionalIncomeSource = true)
    .withAppealInformation(appealInformation)
    .withPenaltyNumber("005000001037")

  val lspPenalty2: LSPDetails = LateSubmissionPenaltyDetails.active(
      ReportingPeriod(2027, Some(1), true),
      penaltyOrder = "2",
      returnSubmitted = true,
      addAdditionalIncomeSource = true)
    .withAppealInformation(appealInformation)
    .withPenaltyNumber("005000001033")

  val lspPenalty3: LSPDetails = LateSubmissionPenaltyDetails.cancelledLateSubmissionPenalty(
      ReportingPeriod(2027, Some(0), true),
      addAdditionalIncomeSource = true)
    .withPenaltyNumber("005000001045")

  override val lsp: Option[LSP] = Some(LSP(
    lspSummary = lspSummary,
    lspDetails = Seq(lspPenalty1, lspPenalty2, lspPenalty3)
  ))

  override def optComplianceData: Option[CompliancePayload] = None

  override val nino: String = "AA211130A"
  override val mtdItId: String = "211130"
  override val utr: String = "0000211130"
  override val description: String = "LSP2 - returns submitted, one success and one rejected first stage appeal"
  override val timemachineDate: String = "30/12/2027"
}
