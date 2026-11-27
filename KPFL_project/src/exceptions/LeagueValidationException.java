package exceptions;
/*
 * Author: Alex C. Christie
 * Date: November 24, 2026
 * Description: Represents a team coach with qualification, role, and team assignment.
 */

public class LeagueValidationException extends Exception {
    public LeagueValidationException(String message)
    {
        super(message);
    }
}
