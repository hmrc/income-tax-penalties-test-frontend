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
import uk.gov.hmrc.incometaxpenaltiestestfrontend.models.hip.penaltyDetails.{LSP, LSPDetails, LSPSummary}

object AB522240B extends UserDetailsData {

  val lspSummary = LSPSummary(
    activePenaltyPoints = 4
  )

  val lspPenalty1: LSPDetails = LateSubmissionPenaltyDetails.dueOrOverdue(
      ReportingPeriod(2027, Some(2)),
      chargeAmount = 200.00,
      penaltyOrder = "4",
      returnSubmitted = false,
      addAdditionalIncomeSource = true)
    .withPenaltyCategory("T")
    .withPenaltyNumber("005000001015")
    .withLspInformalStandover(true)

  val lspPenalty2: LSPDetails = LateSubmissionPenaltyDetails.active(
    ReportingPeriod(2027, Some(1)),
    penaltyOrder = "3",
    returnSubmitted = true
  ).withPenaltyNumber("005000001051")

  val lspPenalty3: LSPDetails = LateSubmissionPenaltyDetails.active(
    ReportingPeriod(2027, Some(0)),
    penaltyOrder = "2"
  ).withPenaltyNumber("005000001095")

  val lspPenalty4: LSPDetails = LateSubmissionPenaltyDetails.active(
    ReportingPeriod(2026, Some(3))
  ).withPenaltyNumber("005000001086")

  override val lsp: Option[LSP] = Some(LSP(
    lspSummary = lspSummary,
    lspDetails = Seq(lspPenalty1, lspPenalty2, lspPenalty3, lspPenalty4)
  ))

  override def optComplianceData: Option[CompliancePayload] = Some(
    CompliancePayload.apply(nino)
      .withObligationDetail(ReportingPeriod(2027, Some(3)), false)
  )

  override val nino: String = "AB522240B"
  override val description: String = "LSP4 - 4 penalties, threshold penalty due (update not submitted) with Informal Standover"
  override val timemachineDate: String = "03/03/2028"
  override val mtdItId: String = "XTIT12345511140"
  override val utr: String = "0000511140"
}

