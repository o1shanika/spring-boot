public class StudentRestController {

    private static Map<String, Student> students = new HashMap<>();

    static {
        students.put("S1001", new Student("S1001", "Dinithi", "IT", 3.7));
        students.put("S1002", new Student("S1002", "Kasun", "CS", 3.5));
    }

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable String id) {
        return students.get(id);
    }

    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        students.put(student.getId(), student);
        return student;
    }
}