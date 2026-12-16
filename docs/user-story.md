As A bank System,
I want my system to generate XML Transfer instruction for each employee and sends them to the bank

The notes should be omitted if they are empty
Add Payment type if it is not 99
Add ChargeDetails if it’s not SHA
Date format must be yyyy-MM-dd HH:mm:ssX.


Given employee transfer instruction to be sent
When the insruction notes are empty,
Then the system should ommit it from the xml attributes
-----------------
Given employee transfer instruction to be sent
When the payment type is 99,
Then the system should ommit it from the xml attributes
-----------------
Given employee transfer instruction to be sent
When the charge details value is SHA,
Then the system should ommit it from the xml attributes
-----------------
Given employee transfer instruction to be sent
When the insruction formatted the data to render XML,
Then the Date format must be yyyy-MM-dd HH:mm:ssX
-----------------
Given employee transfer instruction to be sent
When the insruction formatted the data to render XML,
Then the renderer should validate the transfer reference
-----------------
Given employee transfer instruction to be sent
When the insruction formatted the data to render XML,
Then the renderer should validate the transfer amount to be valid value, non-negative with right scale 