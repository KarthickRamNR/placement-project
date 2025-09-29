//Project-Virtual Classroom Manager using java 

import java.util.*;

class Student {
    private String id;

    public Student(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}

class Assignment {
    private String details;

    public Assignment(String details) {
        this.details = details;
    }

    public String getDetails() {
        return details;
    }
}

class Classroom {
    private String name;
    private Map<String, Student> students;
    private List<Assignment> assignments;
    private Map<String, List<Assignment>> submissions;

    public Classroom(String name) {
        this.name = name;
        this.students = new HashMap<>();
        this.assignments = new ArrayList<>();
        this.submissions = new HashMap<>();
    }

    public String getName() {
        return name;
    }

    public void addStudent(Student student) {
        if (students.containsKey(student.getId())) {
            System.out.println("Warning: Student " + student.getId() + " is already enrolled in " + name + ".");
            return;
        }
        students.put(student.getId(), student);
        System.out.println("Student " + student.getId() + " joined classroom \"" + name + "\".");
    }

    public void scheduleAssignment(String details) {
        Assignment assignment = new Assignment(details);
        assignments.add(assignment);
        System.out.println("New assignment added for \"" + name + "\": " + details);
    }

    public void submitAssignment(String studentId, String details) {
        if (!students.containsKey(studentId)) {
            System.out.println("Error: Student " + studentId + " is not in classroom \"" + name + "\".");
            return;
        }
        Assignment submission = new Assignment(details);
        submissions.computeIfAbsent(studentId, k -> new ArrayList<>()).add(submission);
        System.out.println("Student " + studentId + " submitted assignment in \"" + name + "\": " + details);
    }

    public void listStudents() {
        if (students.isEmpty()) {
            System.out.println("No students enrolled in \"" + name + "\" yet.");
            return;
        }
        System.out.println("Students in \"" + name + "\":");
        for (String id : students.keySet()) {
            System.out.println("   - " + id);
        }
    }

    public void listAssignments() {
        if (assignments.isEmpty()) {
            System.out.println("No assignments scheduled yet for \"" + name + "\".");
            return;
        }
        System.out.println("Assignments for \"" + name + "\":");
        for (Assignment a : assignments) {
            System.out.println("   - " + a.getDetails());
        }
    }
}

class VirtualClassroomManager {
    private Map<String, Classroom> classrooms;

    public VirtualClassroomManager() {
        classrooms = new HashMap<>();
    }

    public void addClassroom(String name) {
        if (classrooms.containsKey(name)) {
            System.out.println("Warning: Classroom \"" + name + "\" already exists.");
            return;
        }
        classrooms.put(name, new Classroom(name));
        System.out.println("Classroom \"" + name + "\" has been created.");
    }

    public Classroom getClassroom(String name) {
        return classrooms.get(name);
    }

    public void listClassrooms() {
        if (classrooms.isEmpty()) {
            System.out.println("No classrooms have been created yet.");
            return;
        }
        System.out.println("Current Classrooms:");
        for (String name : classrooms.keySet()) {
            System.out.println("   - " + name);
        }
    }
}

public class VirtualClassroomApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        VirtualClassroomManager manager = new VirtualClassroomManager();

        System.out.println("Welcome to Virtual Classroom Manager!");
        System.out.println("Type a command to get started.");
        System.out.println("Commands:");
        System.out.println("   add_classroom [name]");
        System.out.println("   add_student [id] [classname]");
        System.out.println("   schedule_assignment [classname] [details]");
        System.out.println("   submit_assignment [id] [classname] [details]");
        System.out.println("   list_classrooms");
        System.out.println("   list_students [classname]");
        System.out.println("   list_assignments [classname]");
        System.out.println("   exit");

        while (true) {
            System.out.print("\nEnter command: ");
            String input = scanner.nextLine();
            String[] parts = input.split(" ", 3);

            try {
                switch (parts[0]) {
                    case "add_classroom":
                        manager.addClassroom(parts[1]);
                        break;

                    case "add_student":
                        if (parts.length < 3) {
                            System.out.println("Usage: add_student [id] [classname]");
                            break;
                        }
                        String studentId = parts[1];
                        String className = parts[2];
                        Classroom classForStudent = manager.getClassroom(className);
                        if (classForStudent == null) {
                            System.out.println("Error: Classroom \"" + className + "\" not found.");
                        } else {
                            classForStudent.addStudent(new Student(studentId));
                        }
                        break;

                    case "schedule_assignment":
                        if (parts.length < 3) {
                            System.out.println("Usage: schedule_assignment [classname] [details]");
                            break;
                        }
                        Classroom classForAssignment = manager.getClassroom(parts[1]);
                        if (classForAssignment == null) {
                            System.out.println("Error: Classroom \"" + parts[1] + "\" not found.");
                        } else {
                            classForAssignment.scheduleAssignment(parts[2]);
                        }
                        break;

                    case "submit_assignment":
                        String[] subParts = input.split(" ", 4);
                        if (subParts.length < 4) {
                            System.out.println("Usage: submit_assignment [id] [classname] [details]");
                            break;
                        }
                        String sid = subParts[1];
                        String cname = subParts[2];
                        String details = subParts[3];
                        Classroom classForSubmission = manager.getClassroom(cname);
                        if (classForSubmission == null) {
                            System.out.println("Error: Classroom \"" + cname + "\" not found.");
                        } else {
                            classForSubmission.submitAssignment(sid, details);
                        }
                        break;

                    case "list_classrooms":
                        manager.listClassrooms();
                        break;

                    case "list_students":
                        if (parts.length < 2) {
                            System.out.println("Usage: list_students [classname]");
                            break;
                        }
                        Classroom classForListStudents = manager.getClassroom(parts[1]);
                        if (classForListStudents == null) {
                            System.out.println("Error: Classroom \"" + parts[1] + "\" not found.");
                        } else {
                            classForListStudents.listStudents();
                        }
                        break;

                    case "list_assignments":
                        if (parts.length < 2) {
                            System.out.println("Usage: list_assignments [classname]");
                            break;
                        }
                        Classroom classForListAssignments = manager.getClassroom(parts[1]);
                        if (classForListAssignments == null) {
                            System.out.println("Error: Classroom \"" + parts[1] + "\" not found.");
                        } else {
                            classForListAssignments.listAssignments();
                        }
                        break;

                    case "exit":
                        System.out.println("Thanks for using Virtual Classroom Manager. Goodbye!");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Unknown command: " + parts[0]);
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}





