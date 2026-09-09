void main() {
    int age = Integer.parseInt(IO.readln("Enter your age : "));
    if ((age <= 0) || (age >= 121)) {
        IO.println("Error age");
    } else if (age >= 60) {
        IO.println("Senlor");
    } else if (age >= 20) {
        IO.println("Aduit");
    } else if (age >= 10) {
        IO.println("Teenager");
    } else {
        IO.println("Child");
    }
}