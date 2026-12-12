class InvalidAgeException extends Exception
{
    public InvalidAgeException(String message)
    {
        super(message);
    }
}
class Registration
{
    public void checkAge(int age) throws InvalidAgeException
    {
        if(age < 18)
        {
            throw new InvalidAgeException("Age must be 18 or above.");
        }

        System.out.println("Registration Successful!");
    }
}
