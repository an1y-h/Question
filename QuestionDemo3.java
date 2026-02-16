import java.util.Scanner;

public class QuestionDemo3 {
    public static void main(String[] args) {
        Question first = new Question();
        first.setText("Who was the inventor of Java?");
        first.setAnswer("James Gosling");

        ChoiceQuestion second = new ChoiceQuestion();
        second.setText("In which conuntry was the inventor of Java born?");
        second.addChoice("Australia", false);
        second.addChoice("Canada", true);
        second.addChoice("Denmark", false);
        second.addChoice("United States", false);
        
        //Data type of first: boolean
        //Reason: Child classes may have exclusive vars/methods not in the parent class.
        presentQuestion(first);
        presentQuestion(second); //second is an object of ChoiceQuestion. --> Upcasting.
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
