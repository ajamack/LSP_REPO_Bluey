Evaluation:

1. Poor encapsulation
- All fields (requesterName, facilityType, hours, etc.) are public.
- Any class can change them, so the object cannot protect its own data.
- Breaks the heuristic "all data should be hidden within its class."

2. God class / violates Single Responsibility
- processReservation() calculates rates, applies discounts, prints the confirmation, writes to reservations.txt, sends the email, and logs the time.
- That is six responsibilities in one method, so the class has many reasons to change.

3. Low cohesion
- The responsibilities above are unrelated (pricing, output, file storage, notification).
- A class should capture one key abstraction.

4. Violates Open/Closed Principle
- if/else chains on facilityType and requesterType.
- Adding a facility (like a lab) or a requester type (like a guest) means editing processReservation().

5. Missing abstractions
- Requester, Facility, and Reservation are key concepts but are just loose Strings and an int.
- Rates and discounts are hardcoded numbers instead of belonging to the objects they describe.

6. Tight coupling
- Directly depends on FileWriter, the "reservations.txt" file name, System.out, and LocalDateTime.
- Changing storage (like to a database) or notification (like real email) requires editing this class.
- Hard to test or reuse any piece separately.