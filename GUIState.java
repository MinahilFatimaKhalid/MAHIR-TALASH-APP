package frontend;

import backend.DataManager;
import backend.LoginPage;

public class GUIState {
    public static DataManager dataManager = new DataManager();
    public static LoginPage loginPage = new LoginPage(dataManager);
}