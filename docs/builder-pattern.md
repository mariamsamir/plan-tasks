When is Builder over-engineering compared with a plain record?
If i have simple object without optional data and all its attribute are required, it is better to use plain record than the builder pattern
In our case the transaction domain has many optional attributes like notes and payment types, so it's better to apply builder pattern.