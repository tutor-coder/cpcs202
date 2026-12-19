/*
 * ============================================================================
 * FCIT-TUTOR | CPCS 202 | STUDENT EXERCISE
 * ============================================================================
 * Problem 2: Vehicular Restriction
 * Link: https://judge.beecrowd.com/en/problems/view/2712
 *
 * WHAT YOU WILL NEED
 * Scanner.nextLine; loops; strings; charAt; ASCII ranges; validation;
 * if/else or switch.
 *
 * PROBLEM DESCRIPTION
 * The vehicle restriction of São Paulo city is a restriction on the circulation
 * of motor vehicles in the city. Implemented since 1996 with the aim of
 * improving environmental conditions by reducing the burden of pollutants in
 * the atmosphere, it has consolidated itself as an instrument to reduce
 * congestion in the main highways of the city, during peak times. In the
 * boundary ways, traffic of trucks and automobiles that are within the
 * restriction is not allowed. There is a scale that determines on which days
 * of the week which vehicles can not travel. This scale is governed by the
 * last digit of the vehicle nameplate, being:
 *
 * Monday, final digit of board 1 and 2
 * Tuesday, final digit of plate 3 and 4
 * Wednesday, digit end of plate 5 and 6
 * Thursday, final digit of plate 7 and 8
 * Friday, final digit of plate 9 and 0
 *
 * The drivers who are caught violating the traffic restriction are charged
 * with a fine and four points in the driver's license.
 *
 * INPUT
 * The first entry line represents the number of N tests (1 <= N < 1000) that
 * should be considered. The other entries are string with maximum size S
 * (1 <= S <= 100) representing each card to be analyzed, such that each card
 * is on a single entry line. The expected format for a valid car plate in
 * São Paulo is "AAA-9999", such that A is a valid character in [A-Z], and 9
 * is a valid numeric digit in [0-9].
 *
 * OUTPUT
 * The set of valid values as output are: MONDAY, TUESDAY, WEDNESDAY, THURSDAY
 * and FRIDAY, according to the predefined constraint table, and FAILURE if
 * the board does not present the defined pattern.
 *
 * EXAMPLES
 * Example 1
 * Input:
 * 3
 * ABC-1234
 * XYZ-1010
 * AAA3333
 * Output:
 * TUESDAY
 * FRIDAY
 * FAILURE
 *
 * Example 2
 * Input:
 * 4
 * abc-1234
 * a-1010
 * ABCD-1234
 * AIQ-2001
 * Output:
 * FAILURE
 * FAILURE
 * FAILURE
 * MONDAY
 *
 * YOUR TASK
 * Implement the problem in main below. Choose your own approach.
 * Print only the required output; do not print input prompts.
 * The problem statement and examples above are provided for reading here.
 * Open the link above to view the original page and its formatting.
 *
 * QUESTIONS? CONTACT FCIT-TUTOR
 * Telegram channel: https://t.me/fcit_tutor
 * WhatsApp: 054 882 3014
 * Email: fcit.tutor@gmail.com
 * ============================================================================
 */
public class P02VehicularRestriction {
    public static void main(String[] args) {
        // TODO: Write your solution here.
    }
}
