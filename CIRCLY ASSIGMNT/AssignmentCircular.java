import java.util.Scanner;

     static class QueueProblem extends RuntimeException {
        QueueProblem(String message) {
            super(message);
        }
    }
    static class MyQueue {
     int[] items;
     int front = 0;
     int rear = -1;
     int count = 0;

    MyQueue(int capacity) {
        items = new int[capacity];
    }

        boolean isEmpty() {
            return count == 0;
        }

        boolean isFull() {
            return count == items.length;
        }

        int findPosition(int value) {
            for (int i = 0; i < count; i++) {
                if (items[(front + i) % items.length] == value) {
                    return i + 1;
                }
            }
            return -1;
        }

        void enqueue(int value) {
            if (isFull()) {
                throw new QueueProblem("Queue-ga waa buuxaa!");
            }
            if (findPosition(value) != -1) {
                throw new QueueProblem(value + " hore ayuu u jiray, duplicate lama oggola!");
            }
            rear = (rear + 1) % items.length;
            items[rear] = value;
            count++;
            System.out.println(value + " waa la geliyay.");
        }

        void dequeue() {
            if (isEmpty()) {
                throw new QueueProblem("Queue-ga waa madhan yahay!");
            }
            System.out.println("Waa la tirtiray: " + items[front]);
            front = (front + 1) % items.length;
            count--;
        }


        void display() {
            if (isEmpty()) {
                System.out.println("Queue-ga waa madhan yahay!");
                return;
            }
            System.out.print("Elements-ka queue-ga: ");
            for (int i = 0; i < count; i++) {
                System.out.print(items[(front + i) % items.length] + " ");
            }
            System.out.println();
        }

        void search(int value) {
            int position = findPosition(value);
            if (position == -1) {
                System.out.println(value + " lama helin.");
            } else {
                System.out.println(value + " wuxuu ku jiraa position " + position);
            }
        }
    }

     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);

         System.out.print("Geli capacity-ga queue-ga: ");
         int capacity = input.nextInt();
         while (capacity <= 0) {
             System.out.print("Geli tiro ka weyn 0: ");
             capacity = input.nextInt();
         }
         MyQueue queue = new MyQueue(capacity);

         System.out.print("Immisa element ayaad marka hore gelinaysaa? ");
         int n = input.nextInt();
         while (n < 0 || n > capacity) {
             System.out.print("Geli tiro u dhexeysa 0 iyo " + capacity + ": ");
             n = input.nextInt();
         }

         int added = 0;
         while (added < n) {
             System.out.print("Geli element " + (added + 1) + ": ");
             try {
                 queue.enqueue(input.nextInt());
                 added++;
             } catch (QueueProblem e) {
                 System.out.println(e.getMessage());
             }
         }

         int choice;
         do {
             System.out.println("\n===== CIRCULAR QUEUE MENU =====");
             System.out.println("1. Insert");
             System.out.println("2. Delete");
             System.out.println("3. Display");
             System.out.println("4. Search");
             System.out.println("5. Check Empty");
             System.out.println("6. Check Full");
             System.out.println("7. Exit");
             System.out.print("Dooro: ");
             choice = input.nextInt();

             try {
                 switch (choice) {
                     case 1:
                         System.out.print("Geli qiimaha: ");
                         queue.enqueue(input.nextInt());
                         break;
                     case 2:
                         queue.dequeue();
                         break;
                     case 3:
                         queue.display();
                         break;
                     case 4:
                         System.out.print("Maxaad raadinaysaa? ");
                         queue.search(input.nextInt());
                         break;
                     case 5:
                         System.out.println(queue.isEmpty() ? "Haa, waa madhan yahay." : "Maya, ma madhna.");
                         break;
                     case 6:
                         System.out.println(queue.isFull() ? "Haa, waa buuxaa." : "Maya, ma buuxo.");
                         break;
                     case 7:
                         System.out.println("Program-ka waa la xiray.");
                         break;
                     default:
                         System.out.println("Doorasho khaldan!");
                 }
             } catch (QueueProblem e) {
                 System.out.println(e.getMessage());
             }
         } while (choice != 7);

     }




