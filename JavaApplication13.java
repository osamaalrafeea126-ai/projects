/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaapplication13;

/**
 *
 * @author LAPTOP KING
 */
public class JavaApplication13 {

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
        library.borrowItem(mem1, book1);
        library.borrowItem(mem1, book2);
        library.borrowItem(mem1, project1);
        library.borrowItem(mem1, book3); // المفروض يرفض لأنه تجاوز 3

        library.borrowItem(mem2, book3); // ناجحة
        library.borrowItem(mem2, project2); // ناجحة

        // عرض كل الكتب في المكتبة
        System.out.println(" All Books in the Library:");
        library.displayItem();

        // عرض مشاريع السنة الثالثة
        System.out.println(" Third-Year Projects:");
        library.showthirdYearProject();

        // عرض جميع العناصر المعارة
        System.out.println(" Borrowed Items:");
        library.showBprrowedItem();

        // عرض جميع المشاريع المتاحة
        System.out.println("  Available Projects:");
        library.showallAvailableProject();

        // عرض الأعضاء الذين استعارة كتب AI
        System.out.println("  Members Who Borrowed AI Books:");
        library.showMemmbersWhoborrowedAIBook();

        // عرض الأعضاء المتأخرين (مفترض بعد 7 أيام، لكن نجرب)
        System.out.println("  Late Members:");
        library.showLateMemmbers();

        // تجربة إرجاع عنصر
        System.out.println("  Returning an Item:");//اخر دالة تم التنفيز بها 
        library.returnItem("M1", book1);

        // تجربة عرض استعارات عضو
        System.out.println("  Borrowings for Ali:");
        mem1.listBorrowings();

        // تجربة عرض العناصر المتأخرة التي عند عضو
        System.out.println(" Ali's Late Items:");
        mem1.showislateItem();

        // تجربة عرض العناصر المعارة حالياً عند عضو
        System.out.println("  Ali Currently Borrowed:");
        mem1.showBorrowed();

        // تجربة إرجاع عنصر غير مستعار
        System.out.println("  Returning Item Not Borrowed:");
        library.returnItem("M1", book3);

        // عرض جميع الأعضاء
        System.out.println(" Members in Library:");
        library.displayMemmber();

    }
}


    


