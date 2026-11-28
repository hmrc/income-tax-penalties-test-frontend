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

package uk.gov.hmrc.incometaxpenaltiestestfrontend.data.lpp

import uk.gov.hmrc.incometaxpenaltiestestfrontend.data.{LatePaymentPenaltyDetails, UserDetailsData}
import uk.gov.hmrc.incometaxpenaltiestestfrontend.models.ReportingPeriod
import uk.gov.hmrc.incometaxpenaltiestestfrontend.models.hip.financialData.FinancialData
import uk.gov.hmrc.incometaxpenaltiestestfrontend.models.hip.penaltyDetails.{LPP, LPPDetails, Totalisations}

object AA120001C extends UserDetailsData {

  override val totalisations: Option[Totalisations] = Some(
    Totalisations(
      lppEstimatedTotal = 2.19,
      lppPostedTotal = 60.00
    )
  )

  private val principalChargeReference = "XJ002616061018"

  override def optFinancialData(): Option[FinancialData] = Some(
    FinancialData.create(
      totalAccountPostedInterest = Some(60.00)
    )
  )

  val reportingPeriod1 = ReportingPeriod(2026, None)

  val latePaymentPenaltyDetails1: LPPDetails = {
    LatePaymentPenaltyDetails.lpp1DueOrOverdue(
      reportingPeriod1,
      amount = 60.00
    ).withChargeReference(principalChargeReference).copy(chargeClassificationValue = Some("RA"))
  }

  lazy val latePaymentPenaltyDetails2: LPPDetails = LatePaymentPenaltyDetails.lpp2Penalty(
    ReportingPeriod(2027, None),
    2.19,
    principalChargeReference
  ).withChargeReference(principalChargeReference).copy(chargeClassificationValue = Some("RA"))


  override val lpp = Some(LPP(
    manualLPPIndicator = false,
    lppDetails =  Some(Seq(latePaymentPenaltyDetails1, latePaymentPenaltyDetails2))
  ))

  override val nino: String = "AA120001C"
  override val mtdItId: String = "10000"
  override val utr: String = "1000010000"
  override val description: String = "2 LPPs Revenue Amendment - 15-30 days, tax paid - (1 LPP2 ESTIMATE, 1 LPP1 DUE)"
  override val descriptionOverdue: Option[String] = Some("2 LPPs Revenue Amendment - 15-30 days, tax paid - (1 LPP2 ESTIMATE, 1 LPP1 OVERDUE)")

  override val timemachineDate: String = "25/02/2026"
  override val timeMachineDateOverdue: Option[String] = Some("25/03/2026")
}
