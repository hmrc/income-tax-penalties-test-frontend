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

import org.scalatest.matchers.should.Matchers
import org.scalatest.wordspec.AnyWordSpec

class ReportingPeriodSpec extends AnyWordSpec with Matchers {

  "ReportingPeriod" should {
    "keep quarterly due dates when using full tax year dates" in {
      val reportingPeriod = ReportingPeriod(2027, Some(1), useFullTaxYearDates = true)

      reportingPeriod.taxPeriodStartDate shouldBe "2027-04-06"
      reportingPeriod.taxPeriodEndDate shouldBe "2028-04-05"
      reportingPeriod.taxPeriodDueDate shouldBe "2027-08-07"
      reportingPeriod.defaultRecievedDate shouldBe "2027-09-01"
    }

    "retain the existing quarterly dates by default" in {
      val reportingPeriod = ReportingPeriod(2027, Some(1))

      reportingPeriod.taxPeriodStartDate shouldBe "2027-04-06"
      reportingPeriod.taxPeriodEndDate shouldBe "2027-07-05"
      reportingPeriod.taxPeriodDueDate shouldBe "2027-08-07"
      reportingPeriod.defaultRecievedDate shouldBe "2027-09-01"
    }

    "retain the existing annual dates when no quarter is specified" in {
      val reportingPeriod = ReportingPeriod(2027, None)

      reportingPeriod.taxPeriodStartDate shouldBe "2026-04-06"
      reportingPeriod.taxPeriodEndDate shouldBe "2027-04-05"
      reportingPeriod.taxPeriodDueDate shouldBe "2028-01-31"
      reportingPeriod.defaultRecievedDate shouldBe "2028-02-23"
    }
  }
}
