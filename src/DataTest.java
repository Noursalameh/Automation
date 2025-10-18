import java.util.Random;

import org.openqa.selenium.WebElement;

public class DataTest {
WebElement driver;
Random rand=new Random();
String[] FirstNames= {"Nour","Hanadi","Fikri","Razan","Rawan","Sahar"};
String[] LastNames= {"Salameh","Salameh","Salameh","Salameh","Salameh"};
int RandomFirstNames = rand.nextInt(FirstNames.length);
int RandomLastNames = rand.nextInt(LastNames.length);
int radomnumberofemails=rand.nextInt(9999);
int randomNumber = rand.nextInt(10000000); // 0 → 9999999
int randomFax=rand.nextInt(10000000);
String domain="@gmail.com";
String ThefirstName=FirstNames[RandomFirstNames];
String TheLastName=FirstNames[RandomLastNames];
String TheEmail=ThefirstName+TheLastName+radomnumberofemails+domain;
String phoneNumber = String.format("079%07d", randomNumber); // مثال: 079XXXXXXX
String FaxNo=String.format("001%09d",randomFax);
String TheAddressOne = "Amman- Jordan";
int theSelectStateIndex = rand.nextInt(1,10); 
String TheCity="Amman";
String postalCode = "19880";

String LOGINAME = ThefirstName+TheLastName+radomnumberofemails ; 
String Password = "P@$$w0rd";

String ExpectedTextForTheSignUp = "YOUR ACCOUNT HAS BEEN CREATED!";

String TheLogoutMessage ="You have been soso logged off your account. It is now safe to leave the computer.";
}
