# Requirements Document

## 1. Project Overview
* **Purpose:** Payment module of an online-courses marketplace
* **Target Audience:**  Payment providers
* **Tech Stack (Optional): Java

## 2. Functional Requirements

### Requirement 1: [Payment Service]
* **User Story:** As a payment provider, I want to send daily instructor settlements to save the instructor balance.
* **Acceptance Criteria:**
  * WHEN the provide send the settlements THEN the system SHALL parse the file according to Provider type.
  * WHEN an invalid provider is sent, THEN the system SHALL throw an error.
  * When an invalid Settlement format is sent, THEN the system SHALL throw an error
  * The system should save the instructor's settlements

## 3. Non-Functional Requirements
  * The provider is able to send many settlements in one file
  * The settlements shouldn't be duplicated 
  * Are there any limits for the settlements
  * The daily average for sending the settlements

