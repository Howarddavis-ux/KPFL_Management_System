/*
 * Author: Alex C. Christie
 * Date: November 24, 2026
 * Description: Custom exception class for handling league business rule violations.
 */

public class LeagueValidationException extends Exception
{
    public LeagueValidationException(String message)
    {
        super(message);
    }
}