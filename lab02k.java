class IDCard {
    int id;
    String name;
    char gender;
    int age;
    String school;
}

class FacebookPost {
    int postId;
    String username;
    String content;
    int likes;
    int comments;
}

class Phone {
    String brand;
    String model;
    String color;
    int storage;
    double price;
}

class Book {
    int bookId;
    String title;
    String author;
    int pages;
    double price;
}

public class lab02k {
    public static void main(String[] args) {
        //ID Card
        IDCard id1 = new IDCard();
        IDCard id2 = new IDCard();
        IDCard id3 = new IDCard();

        id1.id = 111;
        id1.name = "Tola";
        id1.gender = 'M';
        id1.age = 17;
        id1.school = "ITC";

        id2.id = 222;
        id2.name = "Kompeak";
        id2.gender = 'M';
        id2.age = 16;
        id2.school = "RUPP";

        id3.id = 333;
        id3.name = "Makara";
        id3.gender = 'F';
        id3.age = 19;
        id3.school = "IFL";

        IDCard[] idArr = new IDCard[3];
        idArr[0] = id1;
        idArr[1] = id2;
        idArr[2] = id3;
        System.out.println("\n=== ID Card ===");
        for (int i = 0; i < idArr.length; i++) {
            System.out.println(idArr[i].id + " "
                    + idArr[i].name + " "
                    + idArr[i].gender + " "
                    + idArr[i].age + " "
                    + idArr[i].school);
        }
        FacebookPost post1 = new FacebookPost();
        FacebookPost post2 = new FacebookPost();
        FacebookPost post3 = new FacebookPost();

        post1.postId = 1;
        post1.username = "Dara";
        post1.content = "Hello everyone!";
        post1.likes = 100;
        post1.comments = 20;

        post2.postId = 2;
        post2.username = "Sara";
        post2.content = "Flowers day!";
        post2.likes = 150;
        post2.comments = 30;

        post3.postId = 3;
        post3.username = "Vicheka";
        post3.content = "Enjoy vocation day!";
        post3.likes = 200;
        post3.comments = 45;
        FacebookPost[] postArr = {post1, post2, post3};
        System.out.println("\n=== FACEBOOK POSTS ===");
        for (int i = 0; i < postArr.length; i++) {
            System.out.println(postArr[i].postId + " "
                    + postArr[i].username + " "
                    + postArr[i].content + " "
                    + postArr[i].likes + " likes "
                    + postArr[i].comments + " comments");
        }
        Phone phone1 = new Phone();
        Phone phone2 = new Phone();
        Phone phone3 = new Phone();

        phone1.brand = "Apple";
        phone1.model = "iPhone 16";
        phone1.color = "Black";
        phone1.storage = 128;
        phone1.price = 799.99;

        phone2.brand = "Samsung";
        phone2.model = "Galaxy S25";
        phone2.color = "Blue";
        phone2.storage = 256;
        phone2.price = 899.99;

        phone3.brand = "Xiaomi";
        phone3.model = "Redmi Note";
        phone3.color = "White";
        phone3.storage = 128;
        phone3.price = 249.99;
        Phone[] phoneArr = {phone1, phone2, phone3};
        System.out.println("\n=== PHONES ===");
        for (int i = 0; i < phoneArr.length; i++) {
            System.out.println(phoneArr[i].brand + " " + phoneArr[i].model + " " + phoneArr[i].color + " " + phoneArr[i].storage + "GB $" + phoneArr[i].price);
        }
        Book book1 = new Book();
        Book book2 = new Book();
        Book book3 = new Book();

        book1.bookId = 1;
        book1.title = "Java Basics";
        book1.author = "John";
        book1.pages = 200;
        book1.price = 15.50;

        book2.bookId = 2;
        book2.title = "Python Basics";
        book2.author = "Mary";
        book2.pages = 250;
        book2.price = 18.00;
        book3.bookId = 3;
        book3.title = "Web Development";
        book3.author = "David";
        book3.pages = 300;
        book3.price = 20.00;
        Book[] bookArr = {book1, book2, book3};
        System.out.println("\n=== BOOKS ===");
        for (int i = 0; i < bookArr.length; i++) {
            System.out.println(bookArr[i].bookId + " " + bookArr[i].title + " " + bookArr[i].author + " " + bookArr[i].pages + " pages $" + bookArr[i].price);
        }
    }
}
