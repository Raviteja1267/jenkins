cat <<'EOF' > JenkinsMessage.java
public class JenkinsMessage {
    public static void main(String[] args) {
        String envMessage = System.getenv("BUILD_MESSAGE");
        String message = (envMessage != null && !envMessage.isBlank())
                ? envMessage
                : "Hello from Jenkins! Build is running.";

        System.out.println("=== JENKINS MESSAGE ===");
        System.out.println(message);
        System.out.println("JOB_NAME: " + System.getenv("JOB_NAME"));
        System.out.println("BUILD_NUMBER: " + System.getenv("BUILD_NUMBER"));
    }
}
EOF

javac JenkinsMessage.java
java JenkinsMessage
