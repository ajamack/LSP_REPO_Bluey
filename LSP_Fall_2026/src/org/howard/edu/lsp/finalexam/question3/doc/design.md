CRC Cards:


Class: Requester
Responsibilities:
- Know name, email, and requester type
- Know its discount policy
Collaborators:
- DiscountPolicy

Class: DiscountPolicy (interface)
Implementations: StudentDiscount (50%), FacultyDiscount (75%), NoDiscount
Responsibilities:
- Apply a discount to a cost
Collaborators:
- None

Class: Facility (abstract)
Subclasses: Classroom ($50), ConferenceRoom ($100), Auditorium ($250)
Responsibilities:
- Know facility name
- Know its hourly rate
Collaborators:
- None

Class: Reservation
Responsibilities:
- Know requester, facility, hours, and time processed
- Calculate total cost
Collaborators:
- Requester, Facility, DiscountPolicy

Class: ConfirmationPrinter
Responsibilities:
- Print the reservation confirmation (requester, facility, hours, total)
Collaborators:
- Reservation

Class: ReservationRepository
Responsibilities:
- Save the reservation record to reservations.txt
Collaborators:
- Reservation

Class: NotificationService
Responsibilities:
- Send confirmation to the requester's email
Collaborators:
- Reservation, Requester

Class: ReservationService
Responsibilities:
- Coordinate processing a reservation
- Print the processed timestamp
Collaborators:
- Reservation, ConfirmationPrinter, ReservationRepository, NotificationService