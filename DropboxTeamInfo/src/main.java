import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Dropbox OAuth code:");
        String code = scanner.nextLine();

        String clientId = "oli6jpbpr27lyf";
        String clientSecret = "lmxs4lrpn5xm4kt";
        String redirectUri = "https://oauth.pstmn.io/v1/callback";

        OAuth2Authenticator authenticator = new OAuth2Authenticator(clientId, clientSecret, redirectUri);
        String tokenResponse = authenticator.getAccessToken(code);
        System.out.println("Access Token Response:");
        System.out.println(tokenResponse);

        // Extract access token from response (simple string parsing for demonstration)
        String accessToken = tokenResponse.split("\"access_token\":\"")[1].split("\"")[0];

        DropboxApiClient apiClient = new DropboxApiClient(accessToken);
        String teamInfo = apiClient.getTeamInfo();
        System.out.println("Team Info Response:");
        System.out.println(teamInfo);
    }
}
