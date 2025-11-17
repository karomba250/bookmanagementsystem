package rw.web.bookmanagementsystem;

import rw.web.bookmanagementsystem.module.*;
import rw.web.bookmanagementsystem.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataloaderApplication implements CommandLineRunner {

    private final ProvinceRepository provinceRepository;
    private final DistrictRepository districtRepository;
    private final SectorRepository sectorRepository;
    private final CellRepository cellRepository;
    private final VillageRepository villageRepository;
    private final AuthorRepository authorRepository;
    private final CategoryRepository categoryRepository;
    private final PersonRepository personRepository;
    private final BookRepository bookRepository;
    private final BookBorrowerRepository borrowRecordRepository;

    public DataloaderApplication(ProvinceRepository provinceRepository,
                                 DistrictRepository districtRepository,
                                 SectorRepository sectorRepository,
                                 CellRepository cellRepository,
                                 VillageRepository villageRepository,
                                 AuthorRepository authorRepository,
                                 CategoryRepository categoryRepository,
                                 PersonRepository personRepository,
                                 BookRepository bookRepository,
                                 BookBorrowerRepository bookBorrowerRepository) {
        this.provinceRepository = provinceRepository;
        this.districtRepository = districtRepository;
        this.sectorRepository = sectorRepository;
        this.cellRepository = cellRepository;
        this.villageRepository = villageRepository;
        this.authorRepository = authorRepository;
        this.categoryRepository = categoryRepository;
        this.personRepository = personRepository;
        this.bookRepository = bookRepository;
        this.borrowRecordRepository = bookBorrowerRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        // -------------------------
        // 1️⃣ Location Hierarchy
        // -------------------------
        Province province = new Province("Kigali City");
        provinceRepository.save(province);

        District district = new District("Gasabo", province);
        districtRepository.save(district);

        Sector sector = new Sector("Kimironko", district);
        sectorRepository.save(sector);

        Cell cell = new Cell("Rukiri I", sector);
        cellRepository.save(cell);

        Village village = new Village("Umucyo", cell);
        villageRepository.save(village);

        // -------------------------
        // 2️⃣ Authors & Categories
        // -------------------------
        Author author = new Author("John Doe");
        authorRepository.save(author);

        Category category = new Category("Programming");
        categoryRepository.save(category);

        // -------------------------
        // 3️⃣ Books
        // -------------------------
        Book book = new Book();
        book.setTitle("Java Programming");
        book.setAuthor(author);
        book.setCategory(category);
        book.setIsbn("ISBN123456");
        book.setPublicationYear(2020);
        book.setQuantity(5);
        bookRepository.save(book);

        // -------------------------
        // 4️⃣ Persons (Users)
        // -------------------------
        Person person = new Person();
        person.setFullName("Alice Uwase");
        person.setEmail("alice@example.com");
        person.setPhoneNumber("0781234567");
        person.setVillage(village);
        personRepository.save(person);

        // -------------------------
        // 5️⃣ BorrowRecords
        // -------------------------
        BookBorrower borrowRecord = new BookBorrower();
        borrowRecord.setPerson(person);
        borrowRecord.setBook(book);
        borrowRecord.setBorrowDate(LocalDate.now());
        borrowRecord.setStatus("BORROWED");
        borrowRecordRepository.save(borrowRecord);

        System.out.println("✅ Sample data loaded successfully!");
    }
}
