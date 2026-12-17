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

package uk.gov.hmrc.incometaxpenaltiestestfrontend.models

import java.time.LocalDate
import java.time.format.DateTimeFormatter

case class ReportingPeriod(year: Int, optQuarter: Option[Int], useFullTaxYearDates: Boolean = false) {

  private val reportingPeriodStart = optQuarter match {
    case Some(quarter) => LocalDate.of(year, quarter * 3 + 1, 6)
    case _ => LocalDate.of(year - 1, 4, 6)
  }

  private val reportingPeriodEnd = optQuarter match {
    case None => LocalDate.of(year, 4, 5)
    case Some(quarter) =>
      val (endYear, nextQuarter) = if(quarter == 3) {
        (year + 1, 0)
      } else (year, quarter + 1)
      LocalDate.of(endYear, nextQuarter * 3 + 1, 5)
  }
  val taxYearStart = if(useFullTaxYearDates) LocalDate.of(year, 4, 6) else reportingPeriodStart
  val taxYearEnd = if(useFullTaxYearDates) LocalDate.of(year + 1, 4, 5) else reportingPeriodEnd
  val dateTimeFormatter = DateTimeFormatter.ISO_LOCAL_DATE
  val taxPeriodStartDate = taxYearStart.format(dateTimeFormatter)
  val taxPeriodEndDate = taxYearEnd.format(dateTimeFormatter)
  val taxDueDate = if(optQuarter.isEmpty){
    LocalDate.of(year + 1, 1, 31)
  } else {
    reportingPeriodEnd.plusMonths(1).plusDays(2)
  }
  val taxPeriodDueDate = taxDueDate.format(dateTimeFormatter)
  val penaltyChargeCreationDate: Boolean => String = isDay15to30 => if(isDay15to30) {
    taxDueDate.plusDays(15).format(dateTimeFormatter)
  } else {
    taxDueDate.plusDays(31).format(dateTimeFormatter)
  }
  val penaltyChargeDueDate = taxDueDate.plusDays(45).format(dateTimeFormatter)
  val penaltyExpiryDate = {
    val target = taxDueDate.plusYears(2).plusMonths(1)
    val day = math.min(taxDueDate.getDayOfMonth, target.lengthOfMonth)
    target.withDayOfMonth(day).format(dateTimeFormatter)
  }
  val defaultRecievedDate = taxDueDate.plusMonths(1).minusDays(6).format(dateTimeFormatter)
  val defaultPenaltyPaidDate: Boolean => String = isDay15to30 => if(isDay15to30) {
    taxDueDate.plusDays(40).format(dateTimeFormatter)
  } else {
    taxDueDate.plusDays(50).format(dateTimeFormatter)
  }

  def getIncomeTaxPaidDate(numberOfDaysLate: Int): String = {
    taxDueDate.plusDays(numberOfDaysLate).format(dateTimeFormatter)
  }

  def getPenaltyChargeDueDate(numberOfDaysLate: Int): String = {
    taxDueDate.plusDays(numberOfDaysLate).plusDays(32).format(dateTimeFormatter)
  }
}
