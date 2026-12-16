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

package uk.gov.hmrc.incometaxpenaltiestestfrontend.data.lsp1

import uk.gov.hmrc.incometaxpenaltiestestfrontend.data.{LateSubmissionPenaltyDetails, UserDetailsData}
import uk.gov.hmrc.incometaxpenaltiestestfrontend.models.ReportingPeriod
import uk.gov.hmrc.incometaxpenaltiestestfrontend.models.complianceData.CompliancePayload
import uk.gov.hmrc.incometaxpenaltiestestfrontend.models.hip.penaltyDetails.{AppealInformation, LSP, LSPDetails, LSPSummary}

object AA111121A extends UserDetailsData {

  val lspSummary = LSPSummary(
    activePenaltyPoints = 1
  )

  val appealInformation: Seq[AppealInformation] = AppealInformation.create("UnderAppeal", "Second")
  private val penaltyNumber = "005000001063"
  val lspPenalty1: LSPDetails = LateSubmissionPenaltyDetails.active(
      ReportingPeriod(2027, Some(1), true),
      returnSubmitted = true,
      addAdditionalIncomeSource = true)
    .withAppealInformation(appealInformation).withPenaltyNumber(penaltyNumber)

  override val lsp: Option[LSP] = Some(LSP(
    lspSummary = lspSummary,
    lspDetails = Seq(lspPenalty1)
  ))

  override def optComplianceData: Option[CompliancePayload] = None

  override val nino: String = "AA111121A"
  override val mtdItId: String = "11121"
  override val utr: String = "1000011121"
  override val description: String = "1 LSP Update - (ACTIVE - under second stage appeal)"
  override val timemachineDate: String = "30/09/2027"
}
