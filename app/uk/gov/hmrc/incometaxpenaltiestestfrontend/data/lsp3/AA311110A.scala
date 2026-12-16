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

package uk.gov.hmrc.incometaxpenaltiestestfrontend.data.lsp3

import uk.gov.hmrc.incometaxpenaltiestestfrontend.data.{LateSubmissionPenaltyDetails, UserDetailsData}
import uk.gov.hmrc.incometaxpenaltiestestfrontend.models.ReportingPeriod
import uk.gov.hmrc.incometaxpenaltiestestfrontend.models.complianceData.CompliancePayload
import uk.gov.hmrc.incometaxpenaltiestestfrontend.models.hip.penaltyDetails.{LSP, LSPDetails, LSPSummary}

object AA311110A extends UserDetailsData {

  val lspSummary = LSPSummary(
    activePenaltyPoints = 3
  )

  val lspPenalty1: LSPDetails = LateSubmissionPenaltyDetails.active(
    ReportingPeriod(2027, Some(2), true),
    penaltyOrder = "3",
    returnSubmitted = true,
    addAdditionalIncomeSource = true).withPenaltyNumber("005000001075")

  val lspPenalty2: LSPDetails = LateSubmissionPenaltyDetails.active(
    ReportingPeriod(2027, Some(1), true),
    penaltyOrder = "2",
    addAdditionalIncomeSource = true).withPenaltyNumber("005000001097")

  val lspPenalty3: LSPDetails = LateSubmissionPenaltyDetails.active(
    ReportingPeriod(2027, Some(0), true),
    returnSubmitted = true,
    addAdditionalIncomeSource = true).withPenaltyNumber("005000001083")

  override val lsp: Option[LSP] = Some(LSP(
    lspSummary = lspSummary,
    lspDetails = Seq(lspPenalty1, lspPenalty2, lspPenalty3)
  ))

  override def optComplianceData: Option[CompliancePayload] = None

  override val nino: String = "AA311110A"
  override val mtdItId: String = "311110"
  override val utr: String = "10000311110"
  override val description: String = "3 LSPs - (3 LSP ACTIVE)"
  override val timemachineDate: String = "30/12/2027"
}
