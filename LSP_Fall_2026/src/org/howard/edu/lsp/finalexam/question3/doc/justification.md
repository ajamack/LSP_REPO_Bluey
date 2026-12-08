Justification: 

- Encapsulation: Requester, Facility, and Reservation keep their own data private instead of public fields.

- Single Responsibility / High cohesion: The god method is split up. Reservation calculates cost, ConfirmationPrinter prints, ReservationRepository saves, NotificationService notifies, and ReservationService coordinates. Each class has one reason to change.

- Open/Closed: The if/else chains are replaced by polymorphism. Each Facility subclass knows its rate, and each DiscountPolicy knows its discount. A new facility or requester type is just a new class.

- Real abstractions: Requester, Facility, and Reservation are now classes, not loose Strings.

- Loose coupling: File writing and notification are in their own classes. Switching to a database or real email only changes ReservationRepository or NotificationService.

- Same functionality: Rates, discounts, printed output, the file record, the email message, and the timestamp are all preserved.