/*
 * Copyright 2026 HM Revenue & Customs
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

package models

import play.api.libs.json.{JsArray, JsNull, JsObject, JsValue, Json}

object EnquiryRequest {

  private val contactAddress =
    "FLAT 1,22 ST MARY STREET,CATHAYS,CARDIFF,CF10 1AA"

  private val representativeAddress =
    "129 High Street, London, SW1A 1AA"

  private val firstDocumentPointer =
    "https://bstiazstdevfileupload.blob.core.windows.net/bridgefiles/SharePoint API Documents V03 1.pdf"

  private val secondDocumentPointer =
    "https://bstiazstdevfileupload.blob.core.windows.net/bridgefiles/HVCTS.pdf"

  private val protodataPointer =
    "https://www.sandwell.gov.uk/council-tax/council-tax-bill-explained"

  private val taxPayerCapacity: JsObject =
    Json.obj(
      "code"    -> "TXP",
      "meaning" -> "Council Tax Payer"
    )

  // Confirm the representative code and meaning against the Bridge schema.
  private val representativeCapacity: JsObject =
    Json.obj(
      "code"    -> "REP",
      "meaning" -> ""
    )

  private val emptyRepresentativeCapacity: JsObject =
    Json.obj(
      "code"    -> JsNull,
      "meaning" -> JsNull
    )

  private val emailContactPreference: JsObject =
    Json.obj(
      "email" -> true,
      "phone" -> false,
      "post"  -> false
    )

  private def communications(
    firstName: String,
    lastName: String,
    email: String,
    hasRepresentative: Boolean = false
  ): JsObject =
    Json.obj(
      "repCapacity"               ->
        (if (hasRepresentative) representativeCapacity
         else emptyRepresentativeCapacity),
      "repFirstName"              ->
        (if (hasRepresentative) JsValueStatic.string("David")
         else JsNull),
      "repLastName"               ->
        (if (hasRepresentative) JsValueStatic.string("Wilson")
         else JsNull),
      "repEmail"                  ->
        (if (hasRepresentative) JsValueStatic.string("david.wilson@test.com")
         else JsNull),
      "repTelephoneNumber"        ->
        (if (hasRepresentative) JsValueStatic.string("07700900123")
         else JsNull),
      "repContactPreference"      ->
        (if (hasRepresentative) emailContactPreference
         else JsNull),
      "repContactAddress"         ->
        (if (hasRepresentative) JsValueStatic.string(representativeAddress)
         else JsNull),
      "taxPayerCapacity"          -> taxPayerCapacity,
      "taxPayerFirstName"         -> firstName,
      "taxPayerLastName"          -> lastName,
      "taxPayerEmail"             -> email,
      "taxPayerTelephoneNumber"   -> "07700144456",
      "taxPayerContactPreference" -> emailContactPreference,
      "taxPayerContactAddress"    -> contactAddress
    )

  private def person(
    firstName: String,
    lastName: String,
    email: String,
    hasRepresentative: Boolean = false
  ): JsObject =
    Json.obj(
      "communications"   ->
        communications(firstName, lastName, email, hasRepresentative),
      "customerCapacity" ->
        (if (hasRepresentative) representativeCapacity else taxPayerCapacity),
      "taxPayerCapacity" -> taxPayerCapacity
    )

  private def relationship(hasRepresentative: Boolean): JsObject =
    Json.obj(
      "manifestation" -> Json.obj(
        "artifact_code" -> "CTB",
        "protodata_ptr" -> protodataPointer
      ),
      "type"          ->
        Json.obj(
          "code"    -> "LIB",
          "meaning" -> JsNull
        ),
      "class"         -> Json.obj(
        "code"    -> "CRW",
        "meaning" -> JsNull
      )
    )

  private def product(
    firstName: String,
    lastName: String,
    email: String,
    hasRepresentative: Boolean = false
  ): JsObject =
    Json.obj(
      "person"       -> person(firstName, lastName, email, hasRepresentative),
      "relationship" -> relationship(hasRepresentative)
    )

  private val singleFile: JsArray =
    Json.arr(
      Json.obj(
        "node"         ->
          "/job/compartments/products/@idx=1.2.1/items/@idx=1.2.1.1/data/capacity/code",
        "mime_type"    -> "image/pdf",
        "label"        -> "RYCTB Uploaded Document",
        "is_pointer"   -> true,
        "pointer"      -> firstDocumentPointer,
        "data"         -> JsNull,
        "fileTransfer" -> Json.obj(
          "recipientOrSender" -> "SRN123",
          "name"              -> "first-document.pdf",
          "location"          -> "object-store-location-1",
          "checksum"          -> Json.obj(
            "algorithm" -> "SHA-256",
            "value"     -> "first-document-checksum"
          ),
          "size"              -> 1024,
          "properties"        -> Json.arr()
        )
      )
    )

  private val multipleFiles: JsArray =
    Json.arr(
      Json.obj(
        "node"         ->
          "/job/compartments/products/@idx=1.2.1/items/@idx=1.2.1.1/data/capacity/code",
        "mime_type"    -> "image/pdf",
        "label"        -> "RYCTB Uploaded Document",
        "is_pointer"   -> true,
        "pointer"      -> firstDocumentPointer,
        "data"         -> JsNull,
        "fileTransfer" -> Json.obj(
          "recipientOrSender" -> "SRN123",
          "name"              -> "first-document.pdf",
          "location"          -> "object-store-location-1",
          "checksum"          -> Json.obj(
            "algorithm" -> "SHA-256",
            "value"     -> "first-document-checksum"
          ),
          "size"              -> 1024,
          "properties"        -> Json.arr()
        )
      ),
      Json.obj(
        "node"         ->
          "job.compartments.products[2].data.manifestations",
        "mime_type"    -> "image/pdf",
        "label"        -> "RYCTB Uploaded Document",
        "is_pointer"   -> true,
        "pointer"      -> secondDocumentPointer,
        "data"         -> JsNull,
        "fileTransfer" -> Json.obj(
          "recipientOrSender" -> "SRN123",
          "name"              -> "second-document.pdf",
          "location"          -> "object-store-location-2",
          "checksum"          -> Json.obj(
            "algorithm" -> "SHA-256",
            "value"     -> "second-document-checksum"
          ),
          "size"              -> 2048,
          "properties"        -> Json.arr()
        )
      )
    )

  private def uniqueStatutoryRef(
    reference: String,
    text: String
  ): JsObject =
    Json.obj(
      "unique_statutory_ref" -> reference,
      "text"                 -> text
    )

  private def premises(
    reference: String,
    text: String,
    statements: Seq[JsObject],
    information: Seq[JsObject]
  ): JsArray =
    Json.arr(
      Json.obj(
        "unique_statutory_ref" -> reference,
        "text"                 -> text,
        "statements"           -> statements,
        "information"          -> information
      )
    )

  private def proposition(
    reference: String,
    alterations: Seq[String]
  ): JsObject =
    Json.obj(
      "unique_statutory_ref" -> reference,
      "alterations"          -> alterations
    )

  private def request(
    submissionId: String,
    files: JsArray,
    firstName: String,
    lastName: String,
    email: String,
    premises: JsArray,
    propositions: Seq[JsObject],
    hasRepresentative: Boolean = false
  ): JsValue =
    Json.obj(
      "submissionId"    -> submissionId,
      "submission_date" -> "20261012T000000Z",
      "files"           -> files,
      "product"         -> product(
        firstName,
        lastName,
        email,
        hasRepresentative
      ),
      "premises"        -> premises,
      "proposition"     -> propositions
    )

  // ---------------------------------------------------------
  // Taxpayer-only journeys
  // ---------------------------------------------------------

  val JOB_10: JsValue =
    request(
      submissionId = "12345",
      files = singleFile,
      firstName = "Grace",
      lastName = "Mitchell",
      email = "Grace.Mitchell@test.com",
      premises = premises(
        reference = "J10",
        text = """{"question":"What has changed?","answer":"Another Reason"}""",
        statements = Seq(
          uniqueStatutoryRef(
            reference = "S01",
            text =
              """{"question":"What has changed?","answer":"Several nearby properties have changed use,resulting in a different mix of residential and commercial activity within the area."}"""
          )
        ),
        information = Seq(
          uniqueStatutoryRef(
            reference = "I01",
            text = """{"question":"When did you first become the taxpayer of the property","answer":"02/08/2026"}"""
          )
        )
      ),
      propositions = Seq(
        proposition(
          reference = "P02",
          alterations = Seq(
            """{"question":"When did this change happen?","answer":"20261001T000000Z"}"""
          )
        )
      )
    )

  val JOB_09: JsValue =
    request(
      submissionId = "12345",
      files = singleFile,
      firstName = "Grace",
      lastName = "Mitchell",
      email = "Grace.Mitchell@test.com",
      premises = premises(
        reference = "J09",
        text =
          """{"question":"What has changed?","answer":"There have been changes to the local area that have affected my property"}""",
        statements = Seq(
          uniqueStatutoryRef(
            reference = "S01",
            text =
              """{"question":"What permanent changes have taken place in your local area?","answer":"A new residential housing development has been constructed in the local area,increasing the number of homes and changing the character of the neighbourhood."}"""
          )
        ),
        information = Seq.empty
      ),
      propositions = Seq(
        proposition(
          reference = "P02",
          alterations = Seq(
            """{"question":"When did these permanent changes take place?","answer":"20261001T000000Z"}"""
          )
        )
      )
    )

  val JOB_08: JsValue =
    request(
      submissionId = "123456",
      files = multipleFiles,
      firstName = "John",
      lastName = "Smith",
      email = "john.smith@test.com",
      premises = premises(
        reference = "J08",
        text =
          """{"question":"How has the use of the property changed?","answer":"The property is now used as a business"}""",
        statements = Seq(
          uniqueStatutoryRef(
            reference = "S01",
            text =
              """{"question":"Which parts of your home are being used for business?","answer":"One bedroom on the first floor is used as a home office for administrative work and remote working activities. The remainder of the property is used for residential purposes."}"""
          )
        ),
        information = Seq(
          uniqueStatutoryRef(
            reference = "I08",
            text =
              """{"question":"Has the address of your home changed? ","answer":"Yes. The original property was divided into separate residential units and each unit has been allocated its own address."}"""
          )
        )
      ),
      propositions = Seq(
        proposition(
          reference = "P02",
          alterations = Seq(
            """{"question":"When did all or part of your property become your home?","answer":"20261001T000000Z"}"""
          )
        )
      )
    )

  val JOB_07: JsValue =
    request(
      submissionId = "1234567",
      files = multipleFiles,
      firstName = "John",
      lastName = "Smith",
      email = "john.smith@test.com",
      premises = premises(
        reference = "J07",
        text =
          """{"question":"How has the use of the property changed?","answer":"Part or all of the property is now used as a home"}""",
        statements = Seq(
          uniqueStatutoryRef(
            reference = "S01",
            text =
              """{"question":"Which parts of your property are now used as a home?","answer":"The ground floor and first floor of the property are used as living accommodation,including the kitchen,living room,bedrooms,and bathrooms."}"""
          )
        ),
        information = Seq(
          uniqueStatutoryRef(
            reference = "I07",
            text =
              """{"question":"Has the address of your home changed? ","answer":"Yes. The original property was divided into separate residential units and new addresses were assigned to each dwelling.."}"""
          )
        )
      ),
      propositions = Seq(
        proposition(
          reference = "P02",
          alterations = Seq(
            """{"question":"When did all or part of your property become your home?","answer":"20261001T000000Z"}"""
          )
        )
      )
    )

  val JOB_06: JsValue =
    request(
      submissionId = "1234567",
      files = multipleFiles,
      firstName = "John",
      lastName = "Smith",
      email = "john.smith@test.com",
      premises = premises(
        reference = "J06",
        text =
          """{"question":"How has the property been split or merged?","answer":"The property has been split into two or more separate properties to make smaller properties"}""",
        statements = Seq(
          uniqueStatutoryRef(
            reference = "S01",
            text =
              """{"question":"How has your home been split?","answer":"The property was converted from a single-family house into two self-contained flats. Separate kitchens,bathrooms,and living areas were created,with each flat having its own independent access."}"""
          )
        ),
        information = Seq(
          uniqueStatutoryRef(
            reference = "I06",
            text =
              """{"question":"Has the address of your home changed? ","answer":"Yes. The property address was updated following the completion of building works and has been assigned a new official address by the local authority."}"""
          )
        )
      ),
      propositions = Seq(
        proposition(
          reference = "P02",
          alterations = Seq(
            """{"question":"When was the work to split your home completed?","answer":"20261001T000000Z"}"""
          )
        )
      )
    )

  val JOB_05: JsValue =
    request(
      submissionId = "1234555",
      files = multipleFiles,
      firstName = "Amelia",
      lastName = "Foster",
      email = "Amelia.Foster@test.com",
      premises = premises(
        reference = "J05",
        text =
          """{"question":"How has the property been split or merged?","answer":"The property has been split into two or more separate properties to make smaller properties"}""",
        statements = Seq(
          uniqueStatutoryRef(
            reference = "S01",
            text =
              """{"question":"How have your properties been merged?","answer":"Two adjoining residential properties have been merged into a single dwelling. Internal walls were removed,doorways were created between the properties,and utility services were combined to form one larger residential property"}"""
          )
        ),
        information = Seq(
          uniqueStatutoryRef(
            reference = "I05",
            text =
              """{"question":"Has the address of your home changed? ","answer":"Yes. The property address was updated following the completion of building works and has been assigned a new official address by the local authority."}"""
          )
        )
      ),
      propositions = Seq(
        proposition(
          reference = "P02",
          alterations = Seq(
            """{"question":"When was the work to split your home completed?","answer":"20261001T000000Z"}"""
          )
        )
      )
    )

  val JOB_04: JsValue =
    request(
      submissionId = "1234555",
      files = multipleFiles,
      firstName = "Amelia",
      lastName = "Foster",
      email = "Amelia.Foster@test.com",
      premises = premises(
        reference = "J04",
        text =
          """{"question":"What has changed?","answer":"My property has been demolished,is derelict or is undergoing significant renovation and repairs and cannot be lived in"}""",
        statements = Seq(
          uniqueStatutoryRef(
            reference = "S02",
            text =
              """{"question":"Choose which applies to your property:?","answer":"My property is derelict or in a state of disrepair and cannot be lived in"}"""
          ),
          uniqueStatutoryRef(
            reference = "S01",
            text =
              """{"question":"Select the reason why the property is unhabitable?","answer":"Other (Not Fire Damage or Flood Damage)"}"""
          )
        ),
        information = Seq(
          uniqueStatutoryRef(
            reference = "I06",
            text =
              """{"question":"When did the property become derelict or could not be lived in?","answer":"20250501T000000Z"}"""
          ),
          uniqueStatutoryRef(
            reference = "I01",
            text = """{"question":"When was the property last occupied?","answer":"20250701T000000Z"}"""
          ),
          uniqueStatutoryRef(
            reference = "I07",
            text =
              """{"question":"What do you plan to do with the property?","answer":"I plan to carry out the necessary repairs and improvements to make the property habitable and then use it as my main residence."}"""
          ),
          uniqueStatutoryRef(
            reference = "I08",
            text =
              """{"question":"What do you need to do to make the property habitable?","answer":"The property requires extensive repairs,including roof replacement,electrical rewiring,plumbing repairs,and installation of a heating system."}"""
          ),
          uniqueStatutoryRef(
            reference = "I09",
            text =
              """{"question":"Have you made an planning applications for the property?","answer":"Yes. Planning permission has been approved for renovation and improvement works to the property."}"""
          )
        )
      ),
      propositions = Seq.empty
    )

  val JOB_03: JsValue =
    request(
      submissionId = "1234555",
      files = multipleFiles,
      firstName = "Amelia",
      lastName = "Foster",
      email = "Amelia.Foster@test.com",
      premises = premises(
        reference = "J03",
        text =
          """{"question":"Have you received a Notice of Alteration(NoA) within the last six months?","answer":"Yes"}""",
        statements = Seq(
          uniqueStatutoryRef(
            reference = "S01",
            text =
              """{"question":"Tell us why you think the Council Tax band is wrong?","answer":"I have received a recent band change letter,and i think my neighbouring properties of the same size and type are in a lower Council Tax Band"}"""
          )
        ),
        information = Seq(
          uniqueStatutoryRef(
            reference = "I04",
            text = """{"question":"What date is on the Notice of Alteration?","answer":"20260729T000000Z"}"""
          )
        )
      ),
      propositions = Seq(
        proposition(
          reference = "P01",
          alterations = Seq(
            """{"question":"What do you think your property's Council Tax band should be?","answer":"Band C"}"""
          )
        )
      )
    )

  val JOB_02: JsValue =
    request(
      submissionId = "1234555",
      files = multipleFiles,
      firstName = "Amelia",
      lastName = "Foster",
      email = "Amelia.Foster@test.com",
      premises = premises(
        reference = "J02",
        text =
          """{"question":"Have you received a Notice of Alteration(NoA) within the last six months?","answer":"No"}""",
        statements = Seq(
          uniqueStatutoryRef(
            reference = "S01",
            text =
              """{"question":"Tell us why you think the Council Tax band is wrong?","answer":"Similar neighbouring properties of the same size and type are in a lower Council Tax Band"}"""
          )
        ),
        information = Seq.empty
      ),
      propositions = Seq(
        proposition(
          reference = "P01",
          alterations = Seq(
            """{"question":"What do you think your property's Council Tax band should be?","answer":"Band B"}"""
          )
        )
      )
    )

  val JOB_01: JsValue =
    request(
      submissionId = "1234567",
      files = multipleFiles,
      firstName = "John",
      lastName = "Smith",
      email = "john.smith@test.com",
      premises = premises(
        reference = "J01",
        text =
          """{"question":"How long have you been responsible for paying Council Tax on the property?","answer":"Less than six months"}""",
        statements = Seq(
          uniqueStatutoryRef(
            reference = "S01",
            text =
              """{"question":"Tell us why you think the Council Tax band is wrong?","answer":"Similar neighbouring properties of the same size and type are in a lower Council Tax Band"}"""
          )
        ),
        information = Seq(
          uniqueStatutoryRef(
            reference = "I01",
            text = """{"question":"When did you first become the taxpayer of the property","answer":"02/08/2026"}"""
          )
        )
      ),
      propositions = Seq(
        proposition(
          reference = "P01",
          alterations = Seq(
            """{"question":"What do you think your property's Council Tax band should be?","answer":"Band C"}"""
          )
        ),
        proposition(
          reference = "P02",
          alterations = Seq(
            """{"question":"When did you become responsible for paying Council Tax for your home?","answer":"20260701T000000Z"}"""
          )
        )
      )
    )

  // ---------------------------------------------------------
  // Representative journeys
  //
  // Reuse each taxpayer journey's existing request data.
  // Only the person and relationship structures are changed.
  // ---------------------------------------------------------

  private def withRepresentative(json: JsValue): JsValue = {
    val original = json.as[JsObject]

    val originalProduct =
      (original \ "product").as[JsObject]

    val originalPerson =
      (originalProduct \ "person").as[JsObject]

    val originalCommunications =
      (originalPerson \ "communications").as[JsObject]

    val representativeCommunications =
      originalCommunications ++ Json.obj(
        "repCapacity"          -> representativeCapacity,
        "repFirstName"         -> "David",
        "repLastName"          -> "Wilson",
        "repEmail"             -> "david.wilson@test.com",
        "repTelephoneNumber"   -> "07700900123",
        "repContactPreference" -> emailContactPreference,
        "repContactAddress"    -> representativeAddress
      )

    val representativePerson =
      originalPerson ++ Json.obj(
        "communications"   -> representativeCommunications,
        "customerCapacity" -> representativeCapacity
      )

    val representativeProduct =
      originalProduct ++ Json.obj(
        "person"       -> representativePerson,
        "relationship" -> relationship(hasRepresentative = true)
      )

    original ++ Json.obj(
      "product" -> representativeProduct
    )
  }

  val JOB_10_REP: JsValue = withRepresentative(JOB_10)
  val JOB_09_REP: JsValue = withRepresentative(JOB_09)
  val JOB_08_REP: JsValue = withRepresentative(JOB_08)
  val JOB_07_REP: JsValue = withRepresentative(JOB_07)
  val JOB_06_REP: JsValue = withRepresentative(JOB_06)
  val JOB_05_REP: JsValue = withRepresentative(JOB_05)
  val JOB_04_REP: JsValue = withRepresentative(JOB_04)
  val JOB_03_REP: JsValue = withRepresentative(JOB_03)
  val JOB_02_REP: JsValue = withRepresentative(JOB_02)
  val JOB_01_REP: JsValue = withRepresentative(JOB_01)

  def get(journeyName: EnquiryJobName): JsValue =
    journeyName match {
      case EnquiryJobName.JOB_10 => JOB_10
      case EnquiryJobName.JOB_09 => JOB_09
      case EnquiryJobName.JOB_08 => JOB_08
      case EnquiryJobName.JOB_07 => JOB_07
      case EnquiryJobName.JOB_06 => JOB_06
      case EnquiryJobName.JOB_05 => JOB_05
      case EnquiryJobName.JOB_04 => JOB_04
      case EnquiryJobName.JOB_03 => JOB_03
      case EnquiryJobName.JOB_02 => JOB_02
      case EnquiryJobName.JOB_01 => JOB_01

      case EnquiryJobName.JOB_10_REP => JOB_10_REP
      case EnquiryJobName.JOB_09_REP => JOB_09_REP
      case EnquiryJobName.JOB_08_REP => JOB_08_REP
      case EnquiryJobName.JOB_07_REP => JOB_07_REP
      case EnquiryJobName.JOB_06_REP => JOB_06_REP
      case EnquiryJobName.JOB_05_REP => JOB_05_REP
      case EnquiryJobName.JOB_04_REP => JOB_04_REP
      case EnquiryJobName.JOB_03_REP => JOB_03_REP
      case EnquiryJobName.JOB_02_REP => JOB_02_REP
      case EnquiryJobName.JOB_01_REP => JOB_01_REP
    }

  private object JsValueStatic {
    def string(value: String): JsValue =
      play.api.libs.json.JsString(value)
  }
}

enum EnquiryJobName:
  case JOB_10
  case JOB_09
  case JOB_08
  case JOB_07
  case JOB_06
  case JOB_05
  case JOB_04
  case JOB_03
  case JOB_02
  case JOB_01

  case JOB_10_REP
  case JOB_09_REP
  case JOB_08_REP
  case JOB_07_REP
  case JOB_06_REP
  case JOB_05_REP
  case JOB_04_REP
  case JOB_03_REP
  case JOB_02_REP
  case JOB_01_REP
