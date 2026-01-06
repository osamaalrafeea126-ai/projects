/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package library2;

import java.time.LocalDate;
import java.util.Scanner;

/**
 *
 * @author admin
 */
public class Library2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        /*  
        Library library=new Library();
        Book b1=new Book("author A",200,"pub A","B1","Intro to AI","AI book",2020);
          Book b2 = new Book("Author B", 150, "Pub B", "B2", "Java Basics", "Programming", 2021);
        Project p1 = new Project("Team X", "3", "P1", "AI Project", "AI", 2022);

        library.addItem(b1);
        library.addItem(b2);
        library.addItem(p1);

        Memmber m1 = new Memmber("M1", "Alice");
        Memmber m2 = new Memmber("M2", "Bob");

        library.addMemmbers(m1);
        library.addMemmbers(m2);

        library.borrowItem(m1, b1);
        library.borrowItem(m2, b2);
        library.borrowItem(m1, p1);

        library.showBprrowedItem();
        library.showLateMemmbers();
        library.showthirdYearProject();
        library.showMemmbersWhoborrowedAIBook();
        library.showallAvailableProject();
       }
         */
        // إنشاء كائن من المكتبة
        Library library = new Library();

        // إنشاء عناصر: كتب ومشاريع
        Book book1 = new Book("Author A", 200, "Publisher X", "B1", "Java Basics", "Programming", 2020);
        Book book2 = new Book("Author B", 300, "Publisher Y", "B2", "AI for Beginners", "AI book", 2022);
        Book book3 = new Book("Author C", 150, "Publisher Z", "B3", "Data Structures", "CS", 2021);

        Project project1 = new Project("Team A", "3", "P1", "AI Project", "AI", 2023);
        Project project2 = new Project("Team B", "2", "P2", "Web Project", "Web", 2022);
        Project project3 = new Project("Team C", "3", "P3", "ML Project", "AI", 2024);

        // إضافة العناصر إلى المكتبة
        library.addItem(book1);
        library.addItem(book2);
        library.addItem(book3);
        library.addItem(project1);
        library.addItem(project2);
        library.addItem(project3);

        // إنشاء أعضاء
        Memmber mem1 = new Memmber("M1", "Ali");
        Memmber mem2 = new Memmber("M2", "Sara");

        // إضافة الأعضاء للمكتبة
        library.addMemmbers(mem1);
        library.addMemmbers(mem2);

        // استعارة عناصر
//        library.borrowItem(mem1, book1);
//        library.borrowItem(mem1, book2);
//        library.borrowItem(mem1, project1);
//        library.borrowItem(mem1, book3); // المفروض يرفض لأنه تجاوز 3
//
//        library.borrowItem(mem2, book3); // ناجحة
//        library.borrowItem(mem2, project2); // ناجحة

        LocalDate oldDate = LocalDate.now().minusDays(10);//10 ايام مضت
        BorrowingRecord bor = new BorrowingRecord(book1, oldDate);//  bor يمثل سجل اعارة بتاريخ ماضي

        mem2.getBorrowings().add(bor);//اضف سجل الاعارةالى قاىمة اعارات العضو الاول bor
//        System.out.println("show lates memmber");
//        library.showLateMemmbers();

        // عرض كل الكتب في المكتبة
//        System.out.println(" All Books in the Library:");
//        library.displayItem();

        // عرض مشاريع السنة الثالثة
//        System.out.println(" Third-Year Projects:");
//        library.showthirdYearProject();

        // عرض جميع العناصر المعارة
//        System.out.println(" Borrowed Items:");
//        library.showBprrowedItem();

        // عرض جميع المشاريع المتاحة
//        System.out.println("  Available Projects:");
//        library.showallAvailableProject();

        // عرض الأعضاء الذين استعارة كتب AI
//        System.out.println("  Members Who Borrowed AI Books:");
//        library.showMemmbersWhoborrowedAIBook();

        // عرض الأعضاء المتأخرين (مفترض بعد 7 أيام، لكن نجرب)
//        System.out.println("  Late Members:");
//        library.showLateMemmbers();

        // تجربة إرجاع عنصر
//        System.out.println("  Returning an Item:");//اخر دالة تم التنفيز بها 
//        library.returnItem("M1", "b1");

        // تجربة عرض استعارات عضو
//        System.out.println("  Borrowings for Ali:");
//        mem1.listBorrowings();


//        System.out.println("sig in record: ");//BorrowItem
//        mem1.BorrowItem(book1);
//        mem1.BorrowItem(book2);
//        mem1.BorrowItem(book3);

        // تجربة عرض العناصر المتأخرة التي عند عضو
//        System.out.println(" Ali's Late Items:");
//        mem1.showislateItem();

        // تجربة عرض العناصر المعارة حالياً عند عضو
//        System.out.println("  Ali Currently Borrowed:");
//        mem1.showBorrowed();

        // تجربة إرجاع عنصر غير مستعار
//        System.out.println("  Returning Item Not Borrowed:");
//        library.returnItem("M1", "b3");

        // عرض جميع الأعضاء
//        System.out.println(" Members in Library:");
//        library.displayMemmber();

        ///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
        Scanner in = new Scanner(System.in);
//        Library r1 = new Library();
        int swicthp = 0;
        char chois = 'o';
        while (true) {
            System.out.println("///////////////////////////////////////////////////////////////////////////////");
            System.out.println("to add ( Member / Book / Project ) entre 1 ");
            System.out.println("to access Books enter 2");
            System.out.println("to access Projects enter 3");
            System.out.println("to access Members enter 4");
            System.out.println("to borrow or return a Book  or Project enter 5");
            System.out.println("to EXIT enter 6");
            swicthp = in.nextInt();
            System.out.println("////////////////////////////////////////////////////////////////////////////////");
            switch (swicthp) {
                case 1: {
                    char w = 'o';
                    while (true) {//1 add
                        char q = 'o';
                        System.out.println("///////////////////////////////////////////////////////////////////////////////");
                        System.out.println("to add Member enter 1");
                        System.out.println("to add Book enter 2");
                        System.out.println("to add Project enter 3");
                        System.out.println("to exit enter 4");

                        int addSwitch = 0;
                        addSwitch = in.nextInt();
                        System.out.println("///////////////////////////////////////////////////////////////////////////////");
                        switch (addSwitch) {
                            case 1: {

                                do {
                                    System.out.println("enter Member id : ");
                                    String id = in.nextLine();
                                    System.out.println("name : ");
                                    String n = in.nextLine();
                                    Memmber m1 = new Memmber(id, n);
                                    library.addMemmbers(m1);
                                    System.out.println("Do you want to add another Member (y/n) :");

                                    q = in.next().charAt(0);
                                } while (q == 'y' || q == 'Y');
                                break;
                            }
                            case 2: {
                                do {
                                    System.out.print("Titel : ");
                                    String titel = in.nextLine();
                                    System.out.println("id : ");
                                    String i = in.nextLine();
                                    System.out.print("Enter the Aother Name : ");
                                    String aother = in.nextLine();
                                    System.out.print("Book specialized : ");
                                    String spishliz = in.nextLine();
                                    System.out.print("num of piges : ");
                                    int pigesNum = in.nextInt();
                                    in.nextLine();
                                    System.out.print("Name of publishing house : ");
                                    String publishPlace = in.nextLine();
                                    System.out.print("year of publish : ");
                                    int y = in.nextInt();
//                                    Date DAteOfPublish = Date.creatDate();
                                    Book b1 = new Book(aother, pigesNum, publishPlace, i, titel, spishliz, y);
                                    library.addItem(b1);
                                    System.out.println("Do you want to add another Book (y/n) :");
                                    q = in.next().charAt(0);
                                } while (q == 'y' || q == 'Y');
                                break;
                            }
                            case 3: {
                                do {
                                    System.out.print("Titel : ");
                                    String titel = in.nextLine();
                                    System.out.println("id : ");
                                    String id = in.nextLine();
                                    System.out.print("Name of auther");
                                    String aothers = in.nextLine();
                                    System.out.print("Project specialized : ");
                                    String spishliz = in.nextLine();
                                    System.out.println("");
                                    System.out.print("year of publish : ");
                                    int y = in.nextInt();
//                                    Date DAteOfPublish = Date.creatDate();
                                    System.out.println("Year of Work : ");
                                    String yearOfWork = in.nextLine();
                                    Project p1 = new Project(aothers, yearOfWork, id, titel, spishliz, y);
                                    library.addItem(p1);
                                    System.out.println("Do you want to add another Project (y/n) :");
                                    q = in.next().charAt(0);
                                } while (q == 'y' || q == 'Y');
                                break;
                            }
                            case 4: {
                                System.out.println("Are you sure you want to go to the post minu (y/n) :");
                                w = in.next().charAt(0);
                                break;

                            }

                            default: {
                                System.out.println("wrong input do you want to go to the post minu (Y/n) : ");
                                w = in.next().charAt(0);
                                break;
                            }

                        }
                        q = 'o';
                        if (w == 'y' || w == 'Y') {
                            break;
                        }

                    }
                    break;
                }
                case 2: {
                    char e = 'o';
                    while (true) {//2 book
                        int bookSwitch;
                        System.out.println("///////////////////////////////////////////////////////////////////////////////");
                        System.out.println("to print All Books enter 1");
                        System.out.println("to print All Cur Books enter 2 ");
                        System.out.println("to print All free Books enter 3");
                        System.out.println("to print third year projects enter 4");
                        System.out.println("to searh a Book by ID enter 5");
//                        System.out.println("to searh a Book by Auther name enter 5");
//                        System.out.println("to searh a Book by Publish house name enter 6");
//                        System.out.println("to searh a Book by Book titel enter 7");
//                        System.out.println("to searh a Book by Book spishelize enter 8");
                        System.out.println("to EXIT enter 6");
                        bookSwitch = in.nextInt();
                        System.out.println("///////////////////////////////////////////////////////////////////////////////");
                        switch (bookSwitch) {
                            case 1: {
                                library.displayItem();
                                break;
                            }
                            case 2: {
                                library.showBprrowedItem();
                                break;
                            }
                            case 3: {
                                library.showallAvailableBook();

                                break;
                            }
                            case 4:{
                                library.showthirdYearProject();
                                break;
                            }
                            case 5: {
                                System.out.println("Enter the Book ID : ");
                                in.nextLine();
                                String i = in.nextLine();
                                Book book = (Book) library.findItem(i);
                                if (book == null) {
                                    System.out.println("Book Not Found");
                                } else {
                                    book.printInfo();
                                }
                                break;
                            }
//                            case 5: {
//                                System.out.println("Enter Auther name : ");
//                                String s = in.nextLine();
//                                Book temp = r1.searchBook(1, s);
//                                if (temp == null) {
//                                    System.out.println("Book Not Found");
//                                } else {
//                                    temp.printBook();
//                                }
//                                break;
//                            }
//                            case 6: {
//                                System.out.println("Enter Publish house name : ");
//                                String s = in.nextLine();
//                                Book temp = r1.searchBook(2, s);
//                                if (temp == null) {
//                                    System.out.println("Book Not Found");
//                                } else {
//                                    temp.printBook();
//                                }
//                                break;
//                            }
//                            case 7: {
//                                System.out.println("Enter Book Titel : ");
//                                String s = in.nextLine();
//                                Item temp = r1.search(1, s);
//                                if (temp == null) {
//                                    System.out.println("Book Not Found");
//                                } else {
//                                    ((Book) temp).printBook();
//                                }
//                                break;
//                            }
//                            case 8: {
//                                System.out.println("Enter Book spishelize : ");
//                                String s = in.nextLine();
//                                Item temp = r1.search(2, s);
//                                if (temp == null) {
//                                    System.out.println("Book Not Found");
//                                } else {
//                                    ((Book) temp).printBook();
//                                }
//                                break;
//                            }
                            case 6: {
                                System.out.println("Are you sure you want to go to the post minu (y/n) :");
                                e = in.next().charAt(0);
                                break;
                            }
                            default: {
                                System.out.println("wrong input do you want to go to the post minu (Y/n) : ");
                                e = in.next().charAt(0);
                                break;
                            }

                        }

                        if (e == 'y' || e == 'Y') {
                            break;
                        }

                    }
                    break;
                }
                case 3: {
                    int Projectswitch = 0;
                    char r = 'o';
                    while (true) {//3 project
                        System.out.println("///////////////////////////////////////////////////////////////////////////////");
                        System.out.println("to print All Projects enter 1");
                        System.out.println("to print All Cur Projects enter 2 ");
                        System.out.println("to print All free Projects with specialization enter 3");
                        System.out.println("to searh a Projects by ID enter 4");
//                        System.out.println("to searh a Projects by Authers name enter 5");
//                        System.out.println("to searh a Projects by Book titel enter 6");
//                        System.out.println("to searh a Projects by Book spishelize enter 7");
                        System.out.println("to EXIT enter 5");
                        Projectswitch = in.nextInt();
                        System.out.println("///////////////////////////////////////////////////////////////////////////////");
                        switch (Projectswitch) {
                            case 1: {
                                library.displayItems();
                                break;
                            }
                            case 2: {
                                library.showBprrowedItems();
                                break;
                            }
                            case 3: {
                                System.out.print("enter specialization of the Project : ");
                                String s=in.nextLine();
                                library.showallAvailableProject(s);
                                break;
                            }
                            case 4: {
                                System.out.println("Enter the Project ID : ");
                                in.nextLine();
                                String i = in.nextLine();
                                Project temp = (Project) library.findItem(i);
                                if (temp == null) {
                                    System.out.println("Book Not Found");
                                } else {
                                    temp.printInfo();
                                }
                                break;
                            }
//                            case 5: {
//                                System.out.println("Enter Authers name : ");
//                                String s = in.nextLine();
//                                Project temp = r1.searchProject(s);
//                                if (temp == null) {
//                                    System.out.println("Book Not Found");
//                                } else {
//                                    temp.printProject();
//                                }
//                                break;
//                            }
//                            case 6: {
//                                System.out.println("Enter Project Titel : ");
//                                String s = in.nextLine();
//                                Item temp = r1.search(1, s);
//                                if (temp == null) {
//                                    System.out.println("Project Not Found");
//                                } else {
//                                    ((Project) temp).printProject();
//                                }
//                                break;
//                            }
//                            case 7: {
//                                System.out.println("Enter Project spishelize : ");
//                                String s = in.nextLine();
//                                Item temp = r1.search(2, s);
//                                if (temp == null) {
//                                    System.out.println("Project Not Found");
//                                } else {
//                                    ((Project) temp).printProject();
//                                }
//                                break;
//                            }
                            case 5: {
                                System.out.println("Are you sure you want to go to the post minu (y/n) :");
                                r = in.next().charAt(0);
                                break;
                            }
                            default: {
                                System.out.println("wrong input do you want to go to the post minu (Y/n) : ");
                                r = in.next().charAt(0);
                                break;
                            }

                        }
                        if (r == 'y' || r == 'Y') {
                            break;
                        }

                    }
                    break;
                }
//                break;
                case 4: {
                    int l = 0;
                    char t = 'o';
                    while (true) {
                        System.out.println("///////////////////////////////////////////////////////////////////////////////");
                        System.out.println("to print All Members enter 1");
                        System.out.println("to print All Members With AI spuishlize enter 2");
                        System.out.println("to print LATE Members enter 3");
                        System.out.println("to search Member by ID enter 4");
                        System.out.println("to print Members with AI Books enter 5");
//                        System.out.println("to search Member by Name enter 5");
                        System.out.println("to EXIT enter 6");
                        l = in.nextInt();
                        System.out.println("///////////////////////////////////////////////////////////////////////////////");
                        switch (l) {

                            case 1: {
                                library.displayMemmber();
                                break;
                            }
                            case 2: {
                                String s = in.nextLine();
                                library.showMemmbersWhoborrowedAIBook();
                                break;
                            }
                            case 3: {
                                library.showLateMemmbers();
                                break;
                            }
                            case 4: {
                                System.out.println("enter Member ID : ");
                                in.nextLine();
                                String i = in.nextLine();
                                Memmber temp = library.findMember(i);
                                if (temp == null) {
                                    System.out.println("Member Not Found");
                                } else {
                                    System.out.println(temp.toString());
                                }
                                break;

                            }
                            case 5:{
                                library.showMemmbersWhoborrowedAIBook();
                                break;
                            }
//                            case 5: {
//                                String s = in.nextLine();
//                                Member temp= r1.searchM(s);
//                                if (temp == null) {
//                                    System.out.println("Book Not Found");
//                                } else {
//                                    temp.printInfo();
//                                }
//                                break;
//                            }
                            case 6: {
                                System.out.println("Are you sure you want to go to the post minu (y/n) :");
                                t = in.next().charAt(0);
                                break;
                            }
                            default: {
                                System.out.println("wrong input do you want to go to the post minu (Y/n) : ");
                                t = in.next().charAt(0);
                                break;
                            }

                        }
                        if (t == 'y' || t == 'Y') {
                            break;
                        }

                    }

                    break;
                }
                case 5: {
                    int borrowSwitch = 0;
                    char f = 'o';
                    while (true) {
                        System.out.println("///////////////////////////////////////////////////////////////////////////////");
                        System.out.println("to borrow an Item enter 1");
                        System.out.println("to return an Item enter 2");
                        System.out.println("to print Members who borrowed Books in Durayion enter 3");
                        System.out.println("to EXIT enter 4");
//                        System.out.println("");
                        borrowSwitch = in.nextInt();

                        System.out.println("///////////////////////////////////////////////////////////////////////////////");
                        switch (borrowSwitch) {
                            case 1: {
                                System.out.println("to borrow an Item you need the ID for the Item and the Member");
                                char h = 'o';
                                Item tempI;
                                Memmber tempM;
                                do {
                                    h = 'o';
                                    System.out.print("enter Item ID : ");
                                    String ii = in.nextLine();
                                    tempI = library.findItem(ii);
                                    if (tempI == null) {
                                        System.out.print("Item not found, do you want to try again (y/n) :");
                                        h = in.next().charAt(0);

                                    }
                                } while (h == 'y' || h == 'Y');
                                if (h != 'y' || h != 'Y') {
                                    break;
                                }
                                char mmi = 'o';
                                do {
                                    mmi = 'o';
                                    System.out.print("enter Member ID : ");
                                    String im = in.nextLine();
                                    tempM = library.findMember(im);
                                    if (tempM == null) {
                                        System.out.print("Member not found, do you want to try again (y/n) :");
                                        mmi = in.next().charAt(0);
                                    }
                                } while (mmi == 'y' || mmi == 'Y');
                                if (mmi != 'y' || mmi != 'Y') {
                                    break;
                                }
                                library.borrowItem(tempM, tempI);

                                break;
                            }
                            case 2: {
                                System.out.println("to return an Item you need the ID for the Item and the Member");
                                System.out.print("enter member ID : ");
                                String mid = in.nextLine();
                                System.out.print("enter Item id : ");
                                String IID = in.nextLine();
                                library.returnItem(mid, IID);
                                break;
                            }
                            case 3 :{
                                library.printMembersWhoBoorowedABookInTime();
                                break;
                            }
                            case 4: {
                                System.out.println("Are you sure you want to go to the post minu (y/n) :");
                                f = in.next().charAt(0);
                                break;
                            }
                            default: {
                                System.out.println("wrong input do you want to go to the post minu (Y/n) : ");
                                f = in.next().charAt(0);
                                break;
                            }

                        }
                        if (f == 'y' || f == 'Y') {
                            break;
                        }

                    }
                    break;
                }
                case 6: {
                    System.out.println("Are you sure you want to end program (y/n) :");
                    chois = in.next().charAt(0);
                    break;
                }

                default: {
                    System.out.println("wrong input do you want to end program (Y/n) : ");
                    chois = in.next().charAt(0);
                    if (chois == 'n' || chois == 'N') {
                        break;
                    }
                }

            }
            if (chois == 'y' || chois == 'Y') {
                break;
            }
        }

        ///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    }

}
