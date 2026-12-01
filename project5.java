
import java.util.ArrayList;
import java.util.HashMap;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Scanner;

abstract class Task implements Comparable<Task> {

    protected String title;
    protected String discription;
    protected String status;
    protected int priorty;
    protected int id;

    public Task() {
        title = null;
        discription = null;
        status = null;
        priorty = 0;
    }

    public Task(String title, String discription, String status, int priorty, int id) {
        this.title = title;
        this.discription = discription;
        this.status = status;
        this.priorty = priorty;
        this.id = id;
    }

    @Override
    public int compareTo(Task other) {

        return Integer.compare(this.priorty, other.priorty);
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDiscription(String discription) {
        this.discription = discription;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setPriorty(int priorty) {
        this.priorty = priorty;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public String getDiscription() {
        return discription;
    }

    public String getStatus() {
        return status;
    }

    public int getPriorty() {
        return priorty;
    }

    public int getId() {
        return id;
    }

    public static String returntype() {
        return null;
    }

    @Override
    public String toString() {
        return " Task [title=" + title + ", discription=" + discription + ", status=" + status + ", priorty=" + priorty
                + ", id=" + id + "]";
    }

}

class FeatureTask extends Task {

    private String programer_Name;
    private int feat_hours; // the hours this task need
    static int countfeat = 0;

    public FeatureTask() {
        super();
        programer_Name = null;
        feat_hours = 0;
    }

    public FeatureTask(String programer_Name, int hours, String title, String discription, String status, int priorty,
            int id) {
        super(title, discription, status, priorty, id);
        this.programer_Name = programer_Name;
        this.feat_hours = hours;
    }

    public void setProgramer_Name(String programer_Name) {
        this.programer_Name = programer_Name;
    }

    public void setFeat_hours(int feat_hours) {
        this.feat_hours = feat_hours;
    }

    public String getProgramer_Name() {
        return programer_Name;
    }

    public int getFeat_hours() {
        return feat_hours;
    }

    public static String returntype() {
        return "Feature Task";
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FeatureTask{");
        sb.append("programer_Name=").append(programer_Name);
        sb.append(", feat_hours=").append(feat_hours);
        sb.append('}');
        return "Task type : " + returntype() + "\n" + super.toString() + sb.toString();
    }

}

class BugTask extends Task {

    private String Severity;
    private String bug_reason;
    static int countbug = 0;

    public BugTask() {
        super();
        Severity = null;
        bug_reason = null;
        countbug++;
    }

    public BugTask(String Severity, String bug_reason, String title, String discription, String status, int priorty,
            int id) {
        super(title, discription, status, priorty, id);
        this.Severity = Severity;
        this.bug_reason = bug_reason;
        countbug++;

        if (Severity.equals(Process.Severityenum.BLOCKER.toString())) {
            priorty = 0;
        } else if (Severity.equals(Process.Severityenum.HIGHT.toString())) {
            priorty = 1;
        } else if (Severity.equals(Process.Severityenum.MEDIUM.toString())) {
            priorty = 2;
        } else {
            priorty = 3;
        }

    }

    public void setSeverity(String Severity) {
        this.Severity = Severity;
    }

    public void setBug_reason(String bug_reason) {
        this.bug_reason = bug_reason;
    }

    public String getSeverity() {
        return Severity;
    }

    public String getBug_reason() {
        return bug_reason;
    }

    public static String returntype() {
        return "Bug Task";
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("BugTask{");
        sb.append("Severity=").append(Severity);
        sb.append(", bug_reason=").append(bug_reason);
        sb.append('}');
        return "Task type : " + returntype() + "\n" + super.toString() + sb.toString();
    }

}

class MeetingTask extends Task {

    String meet_Name;
    String date;
    int meet_hours;
    static int countmeet = 0;

    public MeetingTask() {
        super();
        meet_Name = null;
        meet_hours = 0;
        date = null;
    }

    public MeetingTask(String meet_Name, String date, int meet_hours, String title, String discription, String status,
            int priorty, int id) {
        super(title, discription, status, priorty, id);
        this.meet_Name = meet_Name;
        this.date = date;
        this.meet_hours = meet_hours;
        countmeet++;
    }

    public void setMeet_Name(String meet_Name) {
        this.meet_Name = meet_Name;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setMeet_hours(int meet_hours) {
        this.meet_hours = meet_hours;
    }

    public String getMeet_Name() {
        return meet_Name;
    }

    public String getDate() {
        return date;
    }

    public int getMeet_hours() {
        return meet_hours;
    }

    public static String returntype() {
        return "Meeting Task";
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("MeetingTask{");
        sb.append("meet_Name=").append(meet_Name);
        sb.append(", date=").append(date);
        sb.append(", meet_hours=").append(meet_hours);
        sb.append('}');
        return "Task type : " + returntype() + "\n" + super.toString() + sb.toString();
    }

}

class Process {

    static Scanner input = new Scanner(System.in);
    static HashMap<Integer, Task> m = new HashMap<>();
    static Queue<Task> q = new PriorityQueue<>();
    static ArrayList<Task> ar = new ArrayList<>();

    static void proce() {
        while (true) {
            for (Task i : ar) {
                if (i.getPriorty() == 0) {
                    System.out.println("THIS TASK MUST BE SOLVED NOW !!!!! ");
                    System.out.println(i);
                } else if (i.getPriorty() == 1) {
                    System.out.println("this task need solution as soon as possible ");
                }
            }

            boolean keeprun = true;
            do {
                System.out.println(
                        "helo , What do you want do :) \n1- Add task 2- Ubdate Task  3- Search and Info  4- do Tasks \n 5- display all Tasks 6- Delete Task 7- exit \n(1)or(2)or(3)or(4)or(5)or(6)or(7)");
                int choice = input.nextInt();
                switch (choice) {
                    case 1:
                        addtask();
                        break;
                    case 2:
                        ubdate();
                        break;
                    case 3:
                        taskInfo();
                        break;
                    case 4:
                        dotasks();
                        break;
                    case 5:
                        displaytasks();
                        break;
                    case 6:
                        deletetask();
                        break;
                    case 7:
                        System.exit(0);
                        break;

                    default:
                        System.out.println("Wrong , try again \n  ");
                        keeprun = true;
                }
            } while (keeprun);
        }

    }

    static enum status {
        PENDING, INPROCESS, COMPLETED;
    }

    static enum Severityenum {
        BLOCKER, HIGHT, MEDIUM, LOW;
    }

    static String status(int st) {

        switch (st) {
            case 1:
                return Process.status.PENDING.toString();

            case 2:
                return Process.status.INPROCESS.toString();

            case 3:
                return Process.status.COMPLETED.toString();

            default:
                System.out.println("Wrong , try again ");
                return null;

        }

    }

    static String severity(int se) {
        switch (se) {
            case 1:
                return Severityenum.BLOCKER.toString();

            case 2:
                return Severityenum.HIGHT.toString();

            case 3:
                return Severityenum.MEDIUM.toString();

            case 4:
                return Severityenum.LOW.toString();

            default:
                System.out.println("Wrong , try again ");
                return null;
        }
    }

    static Task inAndreturn(int type) { // this method return object
        System.out.println("Ok , enter Task's title");
        String title = input.nextLine();
        System.out.println("Ok , enter Task's ID");
        int id = input.nextInt();
        int priorty = 0;
        boolean keeprun3;
        do {
            System.out.println("Ok , enter Task's priorty \n (1) for Hight \n (2) for Medium \n (3) for Low  ");
            int p = input.nextInt();
            switch (p) {
                case 1:
                case 2:
                case 3:
                    priorty = p;
                    keeprun3 = false;
                    break;
                default:
                    System.out.println("Wrong , try again ");
                    keeprun3 = true;
            }
        } while (keeprun3);

        String stat;
        do {
            String status = null;

            System.out.println(
                    "Ok , enter Task's status \n (1) for Pending \n (2) for In Process \n (3) for Completed ");
            int st = input.nextInt();
            stat = status(st);

        } while (stat == null);

        System.out.println("Ok , enter Task's discreption");
        String descreption = input.nextLine();
        if (type == 1) {
            System.out.println("Ok , enter Task's devolper");
            String programerName = input.nextLine();
            System.out.println("Ok , enter Task's hours");
            int hoursTask = input.nextInt();
            return new FeatureTask(programerName, hoursTask, title, descreption, stat, priorty, id);
        } else if (type == 2) {

            String severit;
            do {
                System.out.println(
                        "Ok , enter Task's Severity (1) for Blocker ! (2) for Hight (3) for Medium (4) for Low ");
                int se = input.nextInt();
                severit = severity(se);
            } while (severit == null);

            System.out.println("Please enter the reason of this bug");
            input.nextLine();
            String bugReason = input.nextLine();
            return new BugTask(severit, bugReason, title, descreption, stat, priorty, id);
        } else {
            System.out.println("Please enter  meeting data");
            input.nextLine();
            String date = input.nextLine();
            System.out.println("Please enter meeting data by hour");
            int meetingLong = input.nextInt();
            System.out.println("Please enter  meeting data");
            input.nextLine();
            String meetName = input.nextLine();
            return new MeetingTask(meetName, date, meetingLong, title, descreption, stat, priorty, id);
        }
    }

    static void addtask() {
        boolean keeprun = true;
        do {
            System.out.println(
                    "What the type you want add \n 1-Feature Task \n 2- Bug Task \n 3- Meeting Task \n 4- exit \n enter (1)or(2)or(3)or(4)");
            int choice = input.nextInt();
            switch (choice) {
                case 1, 2, 3:
                    Task p = inAndreturn(choice);
                    m.put(p.getId(), p);
                    q.add(p);
                    ar.add(p);
                    keeprun = false;
                    break;
                default:
                    System.out.println("Wrong , try again \n  ");
            }
        } while (keeprun);

    }

    static void ubdate() {
        int wrongid = 0;
        for (Task i : ar) {
            System.out.println("Title " + i.getTitle());
            System.out.println("Type " + i.returntype());
            System.out.println("ID " + i.getTitle());
        }
        System.out.println("enter Task's id you want ubdate");
        int idwant = input.nextInt();
        if (m.get(idwant) == null) {
            System.out.println("Wrong id ");
            wrongid++;
        } else {
            int choice;
            Task t = m.get(idwant);
            if (t instanceof FeatureTask) {
                System.out.println(
                        "enter  (1) title  (2) descreption  (3) status (4) priorty \n (5) id (6) programer name (7) hoursTask ");
                choice = input.nextInt();
            } else if (t instanceof MeetingTask) {
                System.out.println(
                        "enter  (1) title  (2) descreption  (3) status (4) priorty \n (5) id (6) Meeting Name (7) date (8) meeting hours ");
                choice = input.nextInt();
            } else {
                System.out.println(
                        "enter  (1) title  (2) descreption  (3) status (4) priorty \n (5) id (6) severit  (7) bug Reason ");
                choice = input.nextInt();
            }
            boolean keeprun = false;
            do {
                switch (choice) {
                    case 1:
                        System.out.println("enter the new title ");
                        String title = input.next();
                        t.setTitle(title);
                        keeprun = false;
                        break;
                    case 2:
                        System.out.println("enter the new descreption ");
                        input.nextLine();
                        String descreption = input.nextLine();
                        t.setDiscription(descreption);
                        keeprun = false;
                        break;
                    case 3:
                        System.out.println("enter the new status \n (1) for Pending  (2) for In Process  (3) for Completed");
                        String st = status(input.nextInt());
                        t.setStatus(st);
                        keeprun = false;
                        break;
                    case 4:
                        System.out.println("enter the new priorty ");
                        int pri = input.nextInt();
                        t.setPriorty(pri);
                        keeprun = false;
                        break;
                    case 5:
                        System.out.println("enter the new id");
                        int id = input.nextInt();
                        t.setId(id);
                        keeprun = false;
                        break;

                    case 6:
                        if (t instanceof FeatureTask) {
                            System.out.println("enter Task's programer name  ");
                            String name = input.next();
                            ((FeatureTask) t).setProgramer_Name(name);
                        } else if (t instanceof BugTask) {
                            System.out.println("enter the severit");
                            String sev = severity(input.nextInt());
                            ((BugTask) t).setSeverity(sev);
                        } else {
                            System.out.println("enter the Meeting name ");
                            String m = input.next();
                            ((MeetingTask) t).setMeet_Name(m);
                        }
                        keeprun = false;
                        break;

                    case 7:
                        if (t instanceof FeatureTask) {
                            System.out.println("enter the hours's task");
                            int h = input.nextInt();
                            ((FeatureTask) t).setFeat_hours(h);
                        } else if (t instanceof BugTask) {
                            System.out.println("enter the new reason of this bug");
                            input.nextLine();
                            String r = input.nextLine();
                            ((BugTask) t).setBug_reason(r);;
                        } else {
                            System.out.println("enter the new date of Meeting ");
                            String d = input.next();
                            ((MeetingTask) t).setDate(d);;
                        }
                        keeprun = false;
                        break;
                    case 8:
                        if (t instanceof BugTask) {
                            System.out.println("enter Meeting hours");
                            int o = input.nextInt();
                            ((MeetingTask) t).setMeet_hours(o);
                            keeprun = false;
                        } else {
                            System.out.println("Wrong , ");
                            keeprun = true;
                        }
                        break;
                    default:
                        System.out.println("Wrong");
                        keeprun = true;
                        break;
                }
            } while (keeprun);
        }
    }

    static Task search(int id) {
        for (Task i : ar) {
            if (i.getId() == id) {
                return i;
            }
        }
        return null;
    }

    static void taskInfo() {
        System.out.println("enter task's id ");
        int id = input.nextInt();
        Task t = search(id);
        if (search(id) != null) {
            System.out.println(t);
        } else {
            System.out.println("NOT Exist");
        }
    }

    static void dotasks() {
        Task t = q.poll();
        if (t != null) {
            System.out.println(t);
        } else {
            System.out.println("No Tasks to do ");
        }
    }

    static void displaytasks() {
        for (Task i : ar) {
            System.out.println(i);
            System.out.println("===============================");
        }
        System.out.println("Feature Task count : " + FeatureTask.countfeat);
        System.out.println("Bug Task count : " + BugTask.countbug);
        System.out.println("Meeting Task count : " + MeetingTask.countmeet);
    }

    static void deletetask() {
        System.out.println("enter task's id");
        int id = input.nextInt();
        Task t = search(id);
        if (t != null) {
            System.out.println(t);
            System.out.println("==========");
            System.out.println("this task will remove , Are you sure \n (1) yes  (2) exit");
            int choice = input.nextInt();
            if (choice == 1) {
                ar.remove(t);
                m.remove(t.getId());
                q.remove(t);
            } else {
                return;
            }
        } else {
            System.out.println("NOT EXIST");
        }
    }
}

public class project5 {

    public static void main(String[] args) {
        Process.proce();
    }
}
