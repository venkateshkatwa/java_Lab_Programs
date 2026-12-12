// Reference adaptation from Java-main.zip. See SOURCE_AUDIT.md.
import java.util.LinkedList;
import java.util.Scanner;

class BusRoute
{
    LinkedList<String> stops = new LinkedList<>();

    void addAtBeginning(String stop)
    {
        stops.addFirst(stop);
        System.out.println("Bus stop '" + stop + "' added at the beginning.");
    }

    void addAtEnd(String stop)
    {
        stops.addLast(stop);
        System.out.println("Bus stop '" + stop + "' added at the end.");
    }

    void addAtPosition(int pos, String stop)
    {
        if (pos < 1 || pos > stops.size() + 1)
        {
            System.out.println("Invalid position.");
            return;
        }
        stops.add(pos - 1, stop);
        System.out.println("Bus stop '" + stop + "' added at position " + pos + ".");
    }

    void removeByName(String stop)
    {
        if (stops.remove(stop))
        {
            System.out.println("Bus stop '" + stop + "' removed successfully.");
        }
        else
        {
            System.out.println("Bus stop '" + stop + "' not found.");
        }
    }

    void removeByPosition(int pos)
    {
        if (pos < 1 || pos > stops.size())
        {
            System.out.println("Bus stop not found at position " + pos + ".");
            return;
        }
        String removed = stops.remove(pos - 1);
        System.out.println("Bus stop '" + removed + "' removed from position " + pos + ".");
    }

    void searchStop(String stop)
    {
        int index = stops.indexOf(stop);
        if (index != -1)
        {
            System.out.println("Bus stop '" + stop + "' found at position " + (index + 1) + ".");
        }
        else
        {
            System.out.println("Bus stop '" + stop + "' not found.");
        }
    }

    void displayRoute()
    {
        if (stops.isEmpty())
        {
            System.out.println("Route is empty.");
            return;
        }
        System.out.println("Bus Route:");
        for (int i = 0; i < stops.size(); i++)
        {
            System.out.print(stops.get(i));
            if (i < stops.size() - 1)
            {
                System.out.print(" -> ");
            }
        }
        System.out.println();
    }
}

public class BusRouteManagementSystem
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        BusRoute route = new BusRoute();
        System.out.println("NAME : Venkatesh Katwa");
        System.out.println("USN : 1BM26CS436T");
        System.out.println();
        int choice;
        do
        {
            System.out.println("\n1. Add at Beginning");
            System.out.println("2. Add at End");
            System.out.println("3. Add at Position");
            System.out.println("4. Remove by Name");
            System.out.println("5. Remove by Position");
            System.out.println("6. Search Stop");
            System.out.println("7. Display Route");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");
            if (!sc.hasNextLine()) {
                break;
            }
            choice = readNumber(sc);
            switch (choice)
            {
                case 1:
                    System.out.print("Enter stop name: ");
                    route.addAtBeginning(readStop(sc));
                    break;
                case 2:
                    System.out.print("Enter stop name: ");
                    route.addAtEnd(readStop(sc));
                    break;
                case 3:
                    System.out.print("Enter position: ");
                    int addPos = readNumber(sc);
                    if (addPos < 1) {
                        System.out.println("Invalid position.");
                        break;
                    }
                    System.out.print("Enter stop name: ");
                    route.addAtPosition(addPos, readStop(sc));
                    break;
                case 4:
                    System.out.print("Enter stop name to remove: ");
                    route.removeByName(readStop(sc));
                    break;
                case 5:
                    System.out.print("Enter position to remove: ");
                    int remPos = readNumber(sc);
                    route.removeByPosition(remPos);
                    break;
                case 6:
                    System.out.print("Enter stop name to search: ");
                    route.searchStop(readStop(sc));
                    break;
                case 7:
                    route.displayRoute();
                    break;
                case 8:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
        while (choice != 8);
        sc.close();
    }

    private static int readNumber(Scanner sc)
    {
        try {
            return sc.hasNextLine() ? Integer.parseInt(sc.nextLine().trim()) : -1;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static String readStop(Scanner sc)
    {
        return sc.hasNextLine() ? sc.nextLine() : "";
    }
}
