# Console integration tests

| Scenario | Input | Expected | Actual |
|---|---|---|---|
| All display options | 1, 2, 3, 4, 0 | Department: Outpatient; room=101; Goodbye | PASS; see menu-1.txt |
| Unknown ID and malformed menu | bad, 99, 5, 999, 0 | Invalid menu input; Unknown or invalid ID; Goodbye | PASS; see menu-2.txt |
| Charge, payment and overpayment | 6, 2, 2000, 7, 2, 3000, 7, 2, 5000, 0 | balance=7000.0; balance=4000.0; Operation rejected | PASS; see menu-3.txt |
| Doctor update visible in appointment | 8, 5, Pediatrics, 4, 0 | Specialization updated; specialization=Pediatrics; Goodbye | PASS; see menu-4.txt |
| Wrong object type and bad amount | 6, 5, 6, 2, abc, 0 | ID is not a patient; Operation rejected; Goodbye | PASS; see menu-5.txt |
| Malformed ID | 5, abc, 0 | Unknown or invalid ID; Goodbye | PASS; see menu-6.txt |
| Exit | 0 | Goodbye | PASS; see menu-7.txt |
