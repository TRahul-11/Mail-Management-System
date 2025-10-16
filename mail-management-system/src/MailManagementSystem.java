import java.util.*;
import java.util.stream.Collectors;

public class MailManagementSystem {

    private List<Mail> mails;
    private Set<String> spamWords;
    private Scanner scanner;


    public MailManagementSystem() {
       mails = new ArrayList<>();
        spamWords = new HashSet<>(Arrays.asList("Lottery", "winner", "prize", "free", "urgent", "congratulation"));
       scanner = new Scanner(System.in);
    }

    public void storeMail(){
        System.out.println("Enter sender Mail");
        String sender = scanner.nextLine();
        System.out.println("Enter Receiver Mail");
        String receiver = scanner.nextLine();
        System.out.println("Enter the subject");
        String subject = scanner.nextLine();
        System.out.println("Enter the content");
        String content = scanner.nextLine();

        Mail mail = new Mail(sender, receiver, subject, content);
        checkspam(mail);
        mails.add(mail);
        System.out.println("Mail stored successfully");
    }

    public void deleteMail(){
        System.out.println("Enter the mail Index to delete");
        int index = scanner.nextInt();
        scanner.nextLine();
        if(index >= 0 && index < mails.size()){
            mails.remove(index);
            System.out.println("Mail deleted successfully");
        }else{
            System.out.println("Invalid mail index");
        }
    }

    public void addTag(){
        System.out.println("Enter the mail index to add tag");
        int index = scanner.nextInt();
        scanner.nextLine();
        if(index >= 0 && index < mails.size()){
            System.out.println("Enter the Tag:");
            String tag = scanner.nextLine();
            mails.get(index).addTag(tag);
            System.out.println("Tag added successfully");
        }else{
            System.out.println("Invalid mail index!");
        }
    }

    public void showStats(){
        System.out.println("Mail statistics");
        System.out.println("Total mail : " + mails.size());
        System.out.println("Enter the number of recent mails to display");
        int n = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Recent " + n + " mails :");
        mails.stream()
                .skip(Math.max(0 , mails.size() - n))
                .forEach(System.out::println);
    }

    public void checkspam(Mail mail){
        String content = mail.getContent().toLowerCase();
        for(String word : spamWords){
            if(content.contains(word)){
                mail.setSpam(true);
                break;
            }
        }
    }

    public void search(){
        System.out.println("Enter search Query");
        String query = scanner.nextLine().toLowerCase();

        List<Mail> results = mails.stream()
                .filter(mail ->
                        mail.getSender().toLowerCase().contains(query) ||
                        mail.getContent().toLowerCase().contains(query) ||
                        mail.getReceiver().toLowerCase().contains(query) ||
                        mail.getSubject().toLowerCase().contains(query) ||
                        mail.getTags().stream().anyMatch(tag -> tag.toLowerCase().contains(query)))
                .collect(Collectors.toList());

        if(results.isEmpty()){
            System.out.println("No Matching Query Found");
        }else{
            System.out.println("Search Results");
            results.forEach(System.out::println);
        }

    }

    public void wildCardSearch(){
        System.out.println("Enter search Query");
      final String pattern = scanner.nextLine().toLowerCase().replace("*", ".*");

        List<Mail> results = mails.stream()
                .filter(mail ->
                        mail.getSender().toLowerCase().matches(pattern) ||
                                mail.getContent().toLowerCase().matches(pattern) ||
                                mail.getReceiver().toLowerCase().matches(pattern) ||
                                mail.getSubject().toLowerCase().matches(pattern) ||
                                mail.getTags().stream().anyMatch(tag -> tag.toLowerCase().contains(pattern)))
                .collect(Collectors.toList());

        if(results.isEmpty()){
            System.out.println("No Matching Query Found");
        }else{
            System.out.println("Wildcard Search Results");
            results.forEach(System.out::println);
        }

    }

    public void displayMenu(){
        System.out.println("Mail Mangement system");
        System.out.println("1. store mail");
        System.out.println("2. delete mail");
        System.out.println("3. add tag");
        System.out.println("4. show statistic");
        System.out.println("5. search");
        System.out.println("6. wildcard search");
        System.out.println("7. Exit");
        System.out.println("Enter your choice");
    }

    public static void main(String[] args) {
        MailManagementSystem system = new MailManagementSystem();
        boolean loop = true;

        while (true){
            system.displayMenu();
            int choice = system.scanner.nextInt();
            system.scanner.nextLine();

            switch (choice){
                case 1:{
                    system.storeMail();
                    break;
                }
                case 2:{
                    system.deleteMail();
                    break;
                }
                case 3:{
                    system.addTag();
                    break;
                }
                case 4:{
                    system.showStats();
                    break;
                }
                case 5:{
                    system.search();
                    break;
                }
                case 6:{
                    system.wildCardSearch();
                    break;
                }
                case 7:{
                    loop = false;
                    System.out.println("Thank you");
                    system.scanner.close();
                    break;
                }
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

}
