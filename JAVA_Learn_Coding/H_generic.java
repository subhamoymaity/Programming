class H_generic {

    // Defining a generic method to print any data type
    public <T> void genericPrint(T t) {
        System.out.println(t);
    }

    public static void main(String[] args) {
        H_generic aObj = new H_generic(); // Creating an object of the class PPratice

        // Calling generic method with different types of arguments
        aObj.genericPrint(101); // Calling generic method with int argument
        aObj.genericPrint("Joy with Java"); // Calling generic method with String argument
        aObj.genericPrint(3.1412343); // Calling generic method with double argument
    }
}
