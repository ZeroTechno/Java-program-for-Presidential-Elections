import java.util.ArrayList;
import java.util.Scanner;

public class LabAct4Midtermnr {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> candidates = new ArrayList<>();
        ArrayList<Integer> votes = new ArrayList<>();
        
        printTopBorder();
        printCenteredText("Presidential Election");
        printEmptyLine();
        printLine("Enter candidate names:");
        
        while (true) {
            System.out.print("│ > ");
            String candidateInput = scanner.nextLine();
            System.out.print("\033[1A");
            System.out.print("\033[K");
            
            if (candidateInput.isEmpty()) {
                break;
            }
            
            candidates.add(candidateInput);
            votes.add(0); // Add zero votes initially
            printLine(candidateInput);
        }
        
        printEmptyLine();
        
        char action;
        do {
            printLine("Cast your vote:");
            
            System.out.print("│ > ");
            String voteInput = scanner.nextLine();
            System.out.print("\033[1A");
            System.out.print("\033[K");
            
            // Check if vote matches a candidate
            int candidateIndex = -1;
            for (int i = 0; i < candidates.size(); i++) {
                if (candidates.get(i).equalsIgnoreCase(voteInput)) {
                    candidateIndex = i;
                    break;
                }
            }
            
            if (candidateIndex != -1) {
                votes.set(candidateIndex, votes.get(candidateIndex) + 1);
                printLine(voteInput + " <enter>");
            } else {
                printLine("Invalid candidate!");
            }
            
            printEmptyLine();
            printLine("Press:");
            printLine("[V] to continue voting");
            printLine("[R] to view results");
            printLine("[Q] to quit");
            
            System.out.print("│ > ");
            String actionInput = scanner.nextLine();
            System.out.print("\033[1A");
            System.out.print("\033[K");
            
            action = actionInput.toUpperCase().charAt(0);
            
            if (action == 'R') {
                showResults(candidates, votes);
                
                printEmptyLine();
                printLine("Press:");
                printLine("[V] to continue voting");
                printLine("[R] to view results");
                printLine("[Q] to quit");
                
                System.out.print("│ > ");
                actionInput = scanner.nextLine();
                System.out.print("\033[1A");
                System.out.print("\033[K");
                
                action = actionInput.toUpperCase().charAt(0);
            }
            
        } while (action == 'V');
        
        if (action != 'R') {
            showResults(candidates, votes);
        }
        
        printEmptyLine();
        printBottomBorder();
        
        scanner.close();
    }
    
    public static void printTopBorder() {
        System.out.println("┌────────────────────────────────────────┐");
    }
    
    public static void printBottomBorder() {
        System.out.println("└────────────────────────────────────────┘");
    }
    
    public static void printEmptyLine() {
        System.out.println("│                                        │");
    }
    
    public static void printLine(String text) {
        System.out.println("│ " + text + padString("", 39 - text.length()) + "│");
    }
    
    public static void printCenteredText(String text) {
        int padding = (40 - text.length()) / 2;
        System.out.println("│" + padString("", padding) + text + padString("", 40 - padding - text.length()) + "│");
    }
    
    public static void showResults(ArrayList<String> candidates, ArrayList<Integer> votes) {
        printEmptyLine();
        printCenteredText("PRESIDENTIAL ELECTION RESULTS");
        printEmptyLine();
        printLine("Candidates:          Results:");
        
        int totalVotes = 0;
        int maxVotes = 0;
        ArrayList<Integer> winners = new ArrayList<>();
        
        for (int i = 0; i < candidates.size(); i++) {
            int currentVotes = votes.get(i);
            String candidateLine = (char)('A' + i) + ". " + candidates.get(i);
            
            StringBuilder resultLine = new StringBuilder(candidateLine);
            int spaceRequired = 22 - candidateLine.length();
            for (int j = 0; j < spaceRequired; j++) {
                resultLine.append(" ");
            }
            resultLine.append(currentVotes);
            
            printLine(resultLine.toString());
            
            totalVotes += currentVotes;
            
            if (currentVotes > maxVotes) {
                maxVotes = currentVotes;
                winners.clear();
                winners.add(i);
            } else if (currentVotes == maxVotes) {
                winners.add(i);
            }
        }
        
        printEmptyLine();
        
        String winner = winners.size() == 1 ? 
                        candidates.get(winners.get(0)) : 
                        "TIE between " + getTieDetails(candidates, winners);
        
        printLine("Winner: " + winner);
        printLine("TOTAL VOTES: " + totalVotes);
    }
    
    public static String getTieDetails(ArrayList<String> candidates, ArrayList<Integer> indices) {
        StringBuilder tieDetails = new StringBuilder();
        for (int i = 0; i < indices.size(); i++) {
            tieDetails.append(candidates.get(indices.get(i)));
            if (i < indices.size() - 1) {
                tieDetails.append(" and ");
            }
        }
        return tieDetails.toString();
    }
    
    public static String padString(String s, int n) {
        return String.format("%-" + n + "s", s);
    }
}
