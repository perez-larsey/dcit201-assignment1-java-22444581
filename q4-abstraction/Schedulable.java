// Name: Tsakele-Larsey Perez Nii Nai
// Student ID: 22444581
// Question 4: Abstraction (Student Notification Service) - Schedulable interface

// Any class that can be scheduled for later sending implements this.
// Classes that are not related by inheritance can still share it.
public interface Schedulable {

    String schedule(String dateTime);
}