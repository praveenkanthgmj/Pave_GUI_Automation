@smoke
Feature: Validation of TIBCO Migration Accelerator Suite

#This @validate test case Validates Basic UI operations and all the accelerator functionality as expected

  @Validate @uploadMapper @upload @KafkaValidate  @schemaValidation @XsltValidation @ConnectorValidate @MapperValidate @APIValidator @accelerator
  Scenario Outline: Upload test data file into TIBCO Migration accelerator
    Given the user navigate to the login page
    Then the user validate the page title as expected
    #Then user upload the file <projectName> and validate

    Examples:
      | projectName             |
      | "PSY_Testing_Data_Prod" |

  @KafkaValidate @Validate
  Scenario Outline: Kafka accelerator validation
    Then the user navigates back to Home page
    Then the user perform search <projectName> in search bar
    And the user extracts the project ID for <projectName> from the main projects page
    Then the user navigates to Kafka accelerator page <projectName>
    And the user initiates the "<Type>" download for project <projectName> from the Kafka page
    And the user finalizes the "<Type>" download for <projectName> from the Downloads page
    Then the user navigates back to Home page
    Then the user navigates  Back to Kafka accelerator page <projectName>
    Then the user validate Kafka Total Queues & Topics value
    Then Verify Kafka output file content <projectName>
    Then the user click on Kafka view button
    Then Verify Kafka Topic Resource count
    Then Verify Shell Script kafka topic create count
    Then Verify Flink Jobs tab
    Then Closing Kafka topic configuration window

    Examples:
      | projectName             | Type  |
      | "PSY_Testing_Data_Prod" | KAFKA |


  @schemaValidation @Validate
  Scenario Outline: Schema accelerator validation
    Then the user navigates back to Home page
    Then the user perform search <projectName> in search bar
    And the user extracts the project ID for <projectName> from the main projects page
    Then the user navigates to Schema accelerator page <projectName>
    And the user initiates the "<Type>" download for project <projectName> from the Schema page
    And the user finalizes the "<Type>" download for <projectName> from the Downloads page
    Then the user navigates back to Home page
    Then the user navigates  Back to Schema accelerator page <projectName>
    Then Verify Schema output file content <projectName> against UI and expected output file

    Examples:
      | projectName             | Type   |
      | "PSY_Testing_Data_Prod" | SCHEMA |

  @XsltValidation @Validate
  Scenario Outline: Xslt accelerator validation
    Then the user navigates back to Home page
    Then the user perform search <projectName> in search bar
    And the user extracts the project ID for <projectName> from the main projects page
    Then the user navigates to Xslt accelerator page <projectName>
    And the user initiates the "<Type>" download for project <projectName> from the Xslt page
    And the user finalizes the "<Type>" download for <projectName> from the Downloads page
    Then the user navigates back to Home page
    Then the user navigates  Back to Xslt accelerator page <projectName>
    Then Verify Xslt output file content <projectName> against UI and expected output file
    Then the user validate XML transform for xslt files for <projectName> the file <transformfile>
    Then the user check for XML transform upload succesfull
    Examples:
      | projectName             | transformfile | Type |
      | "PSY_Testing_Data_Prod" | "activate"    | XSL  |

  @ConnectorValidate @Validate
  Scenario Outline: Connector accelerator validation
    Then the user navigates back to Home page
    Then the user perform search <projectName> in search bar
    And the user extracts the project ID for <projectName> from the main projects page
    Then the user navigates to Connector accelerator page <projectName>
    And the user initiates the "<Type>" download for project <projectName> from the Connector page
    And the user finalizes the "<Type>" download for <projectName> from the Downloads page
    Then the user navigates back to Home page
    Then the user navigates back to Connector accelerator page <projectName>
    Then the user validate Connectors Total Connections
    Then Verify Connector output file content <projectName>

    Examples:
      | projectName             | Type      |
      | "PSY_Testing_Data_Prod" | CONNECTOR |

  @MapperValidate @Validate
  Scenario Outline: Mapper accelerator validation
    Then the user navigates back to Home page
    Then the user perform search <projectName> in search bar
    And the user extracts the project ID for <projectName> from the main projects page
    Then the user navigates to Mapper accelerator page <projectName>
    And the user initiates the "<Type>" download for project <projectName> from the Mapper page
    And the user finalizes the "<Type>" download for <projectName> from the Downloads page
    Then the user navigates back to Home page
    Then the user navigates back to Mapper accelerator page <projectName>
    Then Verify Mapper output file content <projectName>
    And the user validates the Use Case diagrams <projectName>
    And the user validates the Process diagrams <projectName>

    Examples:
      | projectName             | Type   |
      | "PSY_Testing_Data_Prod" | MAPPER |


  @APIValidator @Validate
  Scenario Outline: API accelerator validation
    Then the user navigates back to Home page
    Then the user perform search <projectName> in search bar
    And the user extracts the project ID for <projectName> from the main projects page
    Then the user navigates to API accelerator page <projectName>
    And the user initiates the "<Type>" download for project <projectName> from the Api page
    And the user finalizes the "<Type>" download for <projectName> from the Downloads page
    Then the user navigates back to Home page
    Then the user navigates back to API accelerator page <projectName>
    Then the user validate Total APIs
    Then Verify API output file content <projectName>

    Examples:
      | projectName             | Type |
      | "PSY_Testing_Data_Prod" | API  |


  @accelerator @Validate
  Scenario Outline: TIBCO Migration Accelerator Suite Validate all the accelerator for the project <projectName>
    Then the user navigates back to Home page
    Then the user perform search <projectName> in search bar
    Then the user delete the project<projectName>
    Then the user click trash icon and navigate to trash page
    Then the user performs a search in Trash search bar
    Then the user restore the project<projectName> from the Trash folder
    Then the user validates the project is restored
    Then the user click on the userGuide icon in Homepage and validate
    Examples:
      | projectName             |
      | "PSY_Testing_Data_Prod" |