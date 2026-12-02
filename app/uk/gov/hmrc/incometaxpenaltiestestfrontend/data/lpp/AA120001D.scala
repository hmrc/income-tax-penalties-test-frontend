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

object AA120001D extends UserDetailsData {

  override val totalisations: Option[Totalisations] = Some(
    Totalisations(
      lppPostedTotal = 60.00
    )
  )

  private val principalChargeReference = "XJ002616061020"

  override def optFinancialData(): Option[FinancialData] = Some(
    FinancialData.create(
      totalAccountPostedInterest = Some(60.00)
    )
  )

  val reportingPeriod1 = ReportingPeriod(2026, None)

  val latePaymentPenaltyDetails1: LPPDetails = {
    LatePaymentPenaltyDetails.lpp1Paid(
      reportingPeriod1,
      amount = 60.00
    ).withChargeReference(principalChargeReference).copy(chargeClassificationValue = Some("RA"))
  }

  val latePaymentPenaltyDetails2: LPPDetails = LatePaymentPenaltyDetails.lpp2Paid(
    reportingPeriod1,
    amount = 60.00,
    principalChargeReference
  ).withChargeReference(principalChargeReference).copy(lpp1LRCalculationAmt = Some(2000.00), lpp1HRCalculationAmt = Some(2000.00)).copy(chargeClassificationValue = Some("RA"))

  override val lpp = Some(LPP(
    manualLPPIndicator = false,
    lppDetails =  Some(Seq(latePaymentPenaltyDetails1, latePaymentPenaltyDetails2))
  ))

  override val nino: String = "AA120001D"
  override val mtdItId: String = "10000"
  override val utr: String = "1000010000"
  override val description: String = "2 LPPs Revenue Amendment - 15-30 days, tax paid - (1 LPP2 Paid 1 LPP1 Paid)"
  override val timemachineDate: String = "25/02/2026"
}
