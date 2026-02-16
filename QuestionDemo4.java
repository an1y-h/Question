import java.util.Scanner;
public class QuestionDemo4 {
    public static void main(String[] args) {
        ChoiceQuestion second = new ChoiceQuestion();
        second.setText("In which conuntry was the inventor of Java born?");
        second.addChoice("Australia", false);
        second.addChoice("Canada", true);
        second.addChoice("Denmark", false);
        second.addChoice("United States", false);

        //Upcasting --> Explicit way
        Question third = (Question)second;
        //third.display();

        //Downcasting --> Must be in the EXPLICIT WAY.
        ChoiceQuestion fourth = (ChoiceQuestion) third;
        fourth.display();// Data type of the first: boolean
        //Reason: Child classes may have exclusive var/methods not in the parent class.
        //presentQuestion(first);
        //presentQuestion(second); // second is an object of the Choice Question. --> Upcasting
    }
    
      public static void presentQuestion(Question q){
        q.display();
        System.out.print("Your answer: ");
        Scanner in = new Scanner(System.in);
        String response = in.nextLine();
        System.out.println(q.checkAnswer(response));
        //q,ExclusiceToChild();
    }
}
