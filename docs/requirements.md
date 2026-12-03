# Requirements Document

## 1. Project Overview
* **Purpose:** Payment module of an online-courses marketplace
* **Target Audience:**  Payment providers
* **Tech Stack (Optional): Java

## 2. Functional Requirements
  * WHEN the provider send the settlements THEN the system SHALL parse the file according to Provider type.
  * WHEN an invalid provider is sent, THEN the system SHALL throw an error.
  * When an invalid Settlement format is sent, THEN the system SHALL throw an error
  * The system should save the instructor's settlements with exact to the cent
  * The system shouldn't duplicate the settlement
  * The system will throw an exception with negative amount.

## 3. Non-Functional Requirements
  * The provider is able to send many settlements in one file
  * The system should be able to save large batch of data

## 4. Open Questions
  * What is the response if the amount is negative or zero?
  * What is The daily average for sending the settlements?
  * Should the system keep the corrupted settlements?
  * Should the service stops when invalid data is sent, or just ignore it?

