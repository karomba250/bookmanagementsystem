package rw.web.bookmanagementsystem;

import rw.web.bookmanagementsystem.module.*;
import rw.web.bookmanagementsystem.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.security.crypto.password.PasswordEncoder;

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
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataloaderApplication(ProvinceRepository provinceRepository,
                                 DistrictRepository districtRepository,
                                 SectorRepository sectorRepository,
                                 CellRepository cellRepository,
                                 VillageRepository villageRepository,
                                 AuthorRepository authorRepository,
                                 CategoryRepository categoryRepository,
                                 PersonRepository personRepository,
                                 BookRepository bookRepository,
                                 BookBorrowerRepository bookBorrowerRepository,
                                 UserRepository userRepository,
                                 PasswordEncoder passwordEncoder) {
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
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        // 1️⃣ Locations
        Province province = provinceRepository.findByName("Kigali City")
                .orElseGet(() -> provinceRepository.save(new Province("Kigali City")));

        District district = districtRepository.findByNameAndProvince("Gasabo", province)
                .orElseGet(() -> districtRepository.save(new District("Gasabo", province)));

        Sector sector = sectorRepository.findByNameAndDistrict("Kimironko", district)
                .orElseGet(() -> sectorRepository.save(new Sector("Kimironko", district)));

        Cell cell = cellRepository.findByNameAndSector("Rukiri I", sector)
                .orElseGet(() -> cellRepository.save(new Cell("Rukiri I", sector)));

        Village village = villageRepository.findByNameAndCell("Umucyo", cell)
                .orElseGet(() -> villageRepository.save(new Village("Umucyo", cell)));

        // 2️⃣ Author & Category
        Author author = authorRepository.findByName("John Doe")
                .orElseGet(() -> authorRepository.save(new Author("John Doe")));

        Category category = categoryRepository.findByName("Programming")
                .orElseGet(() -> categoryRepository.save(new Category("Programming")));

        // 3️⃣ Book
        Book book = bookRepository.findByIsbn("ISBN123456")
                .orElseGet(() -> {
                    Book b = new Book();
                    b.setTitle("Java Programming");
                    b.setAuthor(author);
                    b.setCategory(category);
                    b.setIsbn("ISBN123456");
                    b.setPublicationYear(2020);
                    b.setQuantity(5);
                    return bookRepository.save(b);
                });

        // 4️⃣ Person
        Person person = personRepository.findByEmail("alice@example.com")
                .orElseGet(() -> {
                    Person p = new Person();
                    p.setFullName("Alice Uwase");
                    p.setEmail("alice@example.com");
                    p.setPhoneNumber("0781234567");
                    p.setVillage(village);
                    return personRepository.save(p);
                });

        // 5️⃣ BorrowRecord
        boolean borrowExists = borrowRecordRepository.existsByPersonAndBook(person, book);
        if (!borrowExists) {
            BookBorrower borrowRecord = new BookBorrower();
            borrowRecord.setPerson(person);
            borrowRecord.setBook(book);
            borrowRecord.setBorrowDate(LocalDate.now());
            borrowRecord.setStatus("BORROWED");
            borrowRecordRepository.save(borrowRecord);
        }

        // Create default admin user if none exist
        if (userRepository.count() == 0) {
            User admin = User.builder()
                    .email("admin@example.com")
                    .fullName("Default Admin")
                    .password(passwordEncoder.encode("admin123"))
                    .role(Role.ROLE_ADMIN)
                    .build();
            userRepository.save(admin);
            System.out.println("✅ Default admin created: email=admin@example.com, password=admin123 (please change immediately)");
        }

        System.out.println("✅ Sample data loaded successfully!");
    }
}
