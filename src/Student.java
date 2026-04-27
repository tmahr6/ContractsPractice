public class Student
{
    private String name;
    private int age;
    private String email;

    /**
     * A parameterized constructor for Students, accepts 3 params.
     * @param name the value to be set for name.
     * @param age the value to be set for age.
     * @param email the value to be set for email, but it contains '@'.
     *
     * @pre [name must contain only letters] AND 0 < age < 100 AND [email
     * ends in "@clemson.edu" and contains only standard characters]
     *
     * @post this.name = name AND this.age = age AND this.email = email
     *
     */
    public Student(String name, int age, String email)
    {
        this.name = name;
        this.age = age;
        this.email = email;
    }

    /**
     * Standard getter for name
     *
     * @return name
     *
     * @pre none
     *
     * @post getName = [name with the fist letter uppercased IFF the name is all lowercase.
     * ELSE returns name as-is] AND name = #name AND age = #age AND email = #email.
     *
     */
    public String getName()
    {
        if (name.equals(name.toLowerCase()))
            return Character.toUpperCase(name.charAt(0)) + name.substring(1);
        return name;
    }

    /**
     * Standard getter for age
     *
     * @return age
     *
     * @pre none
     *
     * @post getAge = [returns age as is] AND name = #name AND age = #age AND email = #email.
     *
     */
    public int getAge()
    {
        return age;
    }

    /**
     * Standard getter for email
     *
     * @return email
     *
     * @pre [email ends in "@clemson.edu" and contains only standard characters]
     *
     * @post [email will end in "@clemson.edu" IFF the email does not already end with "@clemson.edu"]
     */
    public String getEmail()
    {
        return email;
    }

    /**
     * Standard setter for name
     *
     * @param aName The value to be set for name
     *
     * @pre [name must contain only letters]
     *
     * @post [this.name = aName]
     */
    public void setName(String aName)
    {
        this.name = aName;
    }

    /**
     * Standard setter for age
     *
     * @param anAge The value to be set for age
     *
     * @pre 0 < age < 100
     *
     * @post [this.age = anAge]
     */
    public void setAge(int anAge)
    {
        this.age = anAge;
    }

    /**
     * Standard setter for email
     *
     * @param anEmail The value to be set for email
     *
     * @pre [email ends in "@clemson.edu" and contains only standard characters]
     *
     * @post [this.email = anEmail]
     */
    public void setEmail(String anEmail)
    {
        this.email = anEmail;
    }

    /**
     * Prints the values associated with students, one value per line.
     * @param aStudent The student object with a name, age, and email that we
     *                 want to print the info of.
     *
     * @pre aStudent != null
     *
     * @post [prints aStudent's information, on each line, and doesn't change the data]
     */
    public static void printStudentInformation(Student aStudent)
    {
        System.out.println("Name: " + aStudent.getName());
        System.out.println("Age: " + aStudent.getAge());
        System.out.println("Email: " + aStudent.getEmail());
    }

    /**
     * Tests to make sure Student is not empty
     *
     * @param obj The object to be tested to see if the object holds values, properly sets the object values
     *            using this.*, and is an instance of a student object
     *
     * @return true or false
     *
     * @pre [must be an object and not a variable]
     *
     * @post [returns the instance of the object being a full student object]
     */
    public boolean equals(Object obj)
    {
        if (obj == null)
            return false;
        if (obj == this)
            return true;
        if(obj instanceof Student other)
            return this.name.equals(other.name) && this.age == other.age && this.email.equals(other.email);
        else
            return false;
    }


}
