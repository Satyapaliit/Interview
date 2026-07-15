import java.io.File;
import java.lang.reflect.Array;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.OptionalInt;
import java.util.concurrent.TimeoutException;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.ui.pages.Emp;
import com.ui.pages.IplTeam;

public class TestClass {

	public TestClass() {
	}

	public static boolean isElementDisplayed(WebDriver driver, By locator, int timeout) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
			wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	public static void main(String[] args) throws InterruptedException {
		
		
		//find the 2nd Most Frequent Char
		Map<Character, Integer>map=new HashMap<Character, Integer>();
		String input="satyapal.kumassr";
		for(char ch:input.toCharArray())
		{
			map.put(ch, map.getOrDefault(ch, 0)+1);
		}
		
		int firstMaxFrequency=0,secondMaxFrequency=0;
		System.out.println(map);
		for(Entry<Character, Integer>entry :map.entrySet())
		{
			int currentFrequency=entry.getValue();
			if(currentFrequency>firstMaxFrequency)
			{
				secondMaxFrequency=firstMaxFrequency;
				firstMaxFrequency=currentFrequency;
			}
			else if(currentFrequency>secondMaxFrequency && currentFrequency<firstMaxFrequency)
			{
				secondMaxFrequency=currentFrequency;
			}
				
		}
		
		System.out.println(firstMaxFrequency);
		System.out.println(secondMaxFrequency);
		
		for(Entry<Character, Integer>entry:map.entrySet())
		{
			if(entry.getValue()==secondMaxFrequency)
			{
				System.out.println("Second Most Frequent Character:"+entry.getKey()+", Frequency:"+secondMaxFrequency);
			}
		}

		/*
		 * ChromeOptions option=new ChromeOptions();
		 * option.addArguments("--start-maximized");
		 * 
		 * String downloadDir=System.getProperty("user.dir")+File.separator+"downloads";
		 * 
		 * Map<String, Object> prefs=new HashMap<>();
		 * prefs.put("download.dafault_directory", downloadDir);
		 * prefs.put("download.prompt_for_download", false);
		 * option.setExperimentalOption("prefs", prefs);
		 * 
		 * WebDriver wd=new ChromeDriver(option);
		 * 
		 * wd.get("https://www.yatra.com/");
		 * 
		 * By departureInputBoxButton=By.
		 * xpath("//div[contains(@aria-label,'Departure Date inputbox') and @role='button']"
		 * );
		 * 
		 * WebDriverWait wait=new WebDriverWait(wd, Duration.ofSeconds(30));
		 * 
		 * 
		 * wait.until(ExpectedConditions.elementToBeClickable(departureInputBoxButton)).
		 * click(); List<WebElement>calMonths=
		 * wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(
		 * "//div[contains(@class,'react-datepicker__month-container')]")));
		 * 
		 * By upcommingDatesLocator=By.
		 * xpath(".//div[contains(@class,'react-datepicker__day') and @aria-disabled='false' and not (contains(@class,'react-datepicker__day--outside-month'))]"
		 * ); By
		 * dayPriceLocator=By.xpath(".//span[contains(@class,'custom-day-content')]");
		 * By monthNameLocator=By.xpath(
		 * ".//span[contains(@class,'react-datepicker__current-month')]"); By
		 * dayInfo=By.xpath(".//div[contains(@class,react-datepicker__day)]");
		 * 
		 * 
		 * for(WebElement month:calMonths) {
		 * //List<WebElement>priceList=month.findElements(dayPriceLocator);
		 * List<WebElement> currentMonthDates=month.findElements(upcommingDatesLocator);
		 * 
		 * 
		 * for(WebElement date:currentMonthDates) {
		 * wait.until(ExpectedConditions.textToBePresentInElement(date, "₹"));
		 * //wait.until(ExpectedConditions.textToBePresentInElement(date.findElement(
		 * dayPriceLocator), "₹")); //System.out.println(date.getText());
		 * System.out.println(date.findElement(dayPriceLocator).getText()); }
		 * 
		 * 
		 * int lowestPrice=Integer.MAX_VALUE; for(WebElement day:currentMonthDates) {
		 * wait.until(ExpectedConditions.textToBePresentInElement(day.findElement(
		 * dayPriceLocator), "₹"));
		 * 
		 * String price=day.findElement(dayPriceLocator).getText().replace("₹",
		 * "").replace(",", ""); if(Integer.parseInt(price)<lowestPrice) {
		 * lowestPrice=Integer.parseInt(price); } //System.out.println(day.getText()); }
		 * System.out.println("Lowest Price for "+
		 * month.findElement(monthNameLocator).getText()+":Rs " +lowestPrice);
		 * System.out.println("Other Days with Similar Price:");
		 * 
		 * for(WebElement day:currentMonthDates) {
		 * wait.until(ExpectedConditions.textToBePresentInElement(day.findElement(
		 * dayPriceLocator), "₹"));
		 * 
		 * String price=day.findElement(dayPriceLocator).getText().replace("₹",
		 * "").replace(",", ""); if(Integer.parseInt(price)==lowestPrice) {
		 * System.out.println(day.getDomAttribute("aria-label").replace("Choose ", ""));
		 * } }
		 * 
		 * 
		 * }
		 * 
		 * 
		 * 
		 * 
		 * 
		 * Thread.sleep(5000);
		 * 
		 * wd.quit();
		 */

		/*
		 * //Red Bus Automation
		 * 
		 * 
		 * ChromeOptions option=new ChromeOptions();
		 * option.addArguments("--start-maximized");
		 * 
		 * String downloadDir=System.getProperty("user.dir")+File.separator+"downloads";
		 * 
		 * Map<String, Object> prefs=new HashMap<>();
		 * prefs.put("download.dafault_directory", downloadDir);
		 * prefs.put("download.prompt_for_download", false);
		 * option.setExperimentalOption("prefs", prefs);
		 * 
		 * WebDriver wd=new ChromeDriver(option); WebDriverWait wait =new
		 * WebDriverWait(wd, Duration.ofSeconds(30));
		 * 
		 * wd.get("https://www.redbus.in/");
		 * 
		 * 
		 * 
		 * By from=By.
		 * xpath("//div[contains(@class,'inputWrapper') and .//input[@id='srcinput']]/ancestor::div[contains(@class,'srcDestWrapper')]"
		 * ); wait.until(ExpectedConditions.elementToBeClickable(from)).click(); String
		 * fromCity="Mumbai";
		 * 
		 * 
		 * wd.switchTo().activeElement().sendKeys(fromCity);
		 * wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
		 * "//div[contains(@class,'suggestionsWrapper')]")));
		 * wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.xpath(
		 * ".//div[contains(@class,'searchCategory')]"), 2)); By
		 * fromCitySearchSuggestion=By.xpath(
		 * "//div[contains(@class,'suggestionsWrapper')]//div[@aria-label='%s']".
		 * formatted(fromCity));
		 * wait.until(ExpectedConditions.visibilityOfElementLocated(
		 * fromCitySearchSuggestion)).click();
		 * 
		 * 
		 * 
		 * By to=By.
		 * xpath("//div[contains(@class,'inputWrapper') and .//input[@id='destinput']]/ancestor::div[contains(@class,'srcDestWrapper')]"
		 * ); wait.until(ExpectedConditions.elementToBeClickable(to)).click();
		 * 
		 * String toCity="Pune"; wd.switchTo().activeElement().sendKeys(toCity);
		 * wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
		 * "//div[contains(@class,'suggestionsWrapper')]")));
		 * wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.xpath(
		 * ".//div[contains(@class,'searchCategory')]"), 2));
		 * 
		 * By toCitySearchSuggestion=By.xpath(
		 * "//div[contains(@class,'suggestionsWrapper')]//div[@aria-label='%s']".
		 * formatted(toCity)); wait.until(ExpectedConditions.visibilityOfElementLocated(
		 * toCitySearchSuggestion)).click();
		 * 
		 * 
		 * wait.until(ExpectedConditions.elementToBeClickable(By.
		 * xpath("//button[@aria-label='Search buses']"))).click();
		 * if(isElementDisplayed(wd,By.xpath("//button[@aria-label='Proceed']"),5)) {
		 * wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
		 * "//button[@aria-label='Proceed']"))).click();
		 * 
		 * }
		 * 
		 * String filter1="SEATER";
		 * wait.until(ExpectedConditions.elementToBeClickable(By.
		 * xpath("//div[contains(@aria-label,'%s') and contains(@class,'mainContainer')]"
		 * .formatted(filter1)))).click();
		 * 
		 * 
		 * wait.until(ExpectedConditions.textToBePresentInElementLocated(By.xpath(
		 * "//span[contains(@class,'subtitle')]"), "buses")); WebElement
		 * noOfBuses=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
		 * "//span[contains(@class,'subtitle')]")));
		 * 
		 * System.out.println(noOfBuses.getText());
		 * 
		 * List<WebElement>
		 * busesList=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.
		 * xpath("//div[contains(@class,'travelsName')]")));
		 * 
		 * while(true) { JavascriptExecutor js=(JavascriptExecutor)wd;
		 * js.executeScript("arguments[0].scrollIntoView({behavior:'smooth'});",
		 * busesList.get(busesList.size() - 3));
		 * busesList=wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.xpath
		 * ("//div[contains(@class,'travelsName')]"),busesList.size()));
		 * if(isElementDisplayed(wd, By.xpath("//span[contains(text(),'End of list')]"),
		 * 0)) { break; } }
		 * 
		 * System.out.println("Buses' Details Present on Current Page:"+busesList.size()
		 * ); for(WebElement bus:busesList) { System.out.println(bus.getText()); }
		 * 
		 * 
		 * 
		 * 
		 * 
		 * wd.quit();
		 */

		/*
		 * wait.until(ExpectedConditions.elementToBeClickable(to)); String
		 * fromCity="mumbai"; String toCity="pune";
		 * 
		 * fromEle.click(); fromEle.sendKeys(fromCity);
		 * 
		 * By searchSuggestion=By.xpath(
		 * "//div[contains(@class,'suggestionsWrapper')]//div[@aria-label='%s']".
		 * formatted(from));
		 */

		// wd.quit();

		/*
		 * //toggle case
		 * 
		 * String test="SatyAPAL KUmagRTAA"; StringBuilder sb=new StringBuilder(test);
		 * 
		 * for(int i=0;i<sb.length();i++) { if(Character.isLowerCase(sb.charAt(i))) {
		 * sb.setCharAt(i, Character.toUpperCase(sb.charAt(i))); } else {
		 * sb.setCharAt(i, Character.toLowerCase(sb.charAt(i))); } }
		 * System.out.println(sb);
		 * 
		 * 
		 * 
		 */

		/*
		 * int[] rods= {1,1,3,24,12,15,16}; int[] output=new int[0]; Arrays.sort(rods);
		 * int iteration=1; while(rods.length>0) { output=Arrays.copyOf(output,
		 * output.length+1); output[iteration-1]=rods.length; //1. find shortest rod
		 * System.out.println("----------------------------------------------------");
		 * System.out.println("Iteration : "+iteration++);
		 * System.out.println(Arrays.toString(rods));
		 * System.out.println("Rods Present : "+rods.length); int
		 * shortestRodLenght=rods[0];
		 * System.out.println("Shortest Length Rod : "+shortestRodLenght);
		 * 
		 * 
		 * //2. remove that rod and subtract this shortest rod length from remainig rods
		 * int index=0; for(int i=0;i<rods.length;i++) { if(rods[i]==shortestRodLenght)
		 * { index++; } else { rods[i]=rods[i]-shortestRodLenght; } } System.out.
		 * println("Array with Shortest Rod Removed and this length subtracted from remaing rods : "
		 * ); rods=Arrays.copyOfRange(rods, index, rods.length);
		 * System.out.println(Arrays.toString(rods));
		 * 
		 * }
		 * 
		 * System.out.println(Arrays.toString(output));
		 * 
		 */

		/*
		 * HashMap<Character, Integer> pointTable=new HashMap<Character, Integer>();
		 * pointTable.put('H', 5); pointTable.put('M', 3); pointTable.put('E', 1);
		 * 
		 * String satyaScorecard="EEH"; String amitScorecard="EEH"; int
		 * satyaScore=0,amitScore=0; for(int i=0;i<satyaScorecard.length();i++) {
		 * satyaScore+=pointTable.get(satyaScorecard.charAt(i));
		 * amitScore+=pointTable.get(amitScorecard.charAt(i)); }
		 * 
		 * if(satyaScore==amitScore) { System.out.println("Tie"); } else
		 * if(satyaScore>amitScore) { System.out.println("Satya Won!"); } else {
		 * System.out.println("Amit Won!"); }
		 */

		/*
		 * String[] input= {"ab","aab","abb","abaaaaaa"}; int[] output=new
		 * int[input.length]; int outputIndex=0;
		 * 
		 * for(String word:input) { int startIndex=1; while(startIndex<word.length()) {
		 * if(word.charAt(startIndex)==word.charAt(startIndex-1)) {
		 * output[outputIndex]+=1; startIndex+=2; } else { startIndex++; } }
		 * outputIndex++;
		 * 
		 * 
		 * }
		 * 
		 * System.out.println(Arrays.toString(output));
		 */

		/*
		 * int[] a= {1,2,0,35,21,0,15,0,6,0}; System.out.println(Arrays.toString(a));
		 * int left=0,right=a.length-1; for(int i:a) { if(i!=0) { a[left]=i; left++; }
		 * 
		 * } for(int i=left;i<=right;i++) { a[i]=0; }
		 * 
		 * Arrays.sort(a,0,left);
		 * 
		 * System.out.println(Arrays.toString(a));
		 */

		/*
		 * List<Emp> empList=new ArrayList<Emp>();
		 * 
		 * empList.add(new Emp(101, "S", "D1", 12)); empList.add(new Emp(102, "A", "D1",
		 * 10)); empList.add(new Emp(103, "B", "D2", 10)); empList.add(new Emp(104, "C",
		 * "D3", 20)); empList.add(new Emp(105, "D", "D4", 25)); empList.add(new
		 * Emp(106, "E", "D4", 30)); empList.add(new Emp(107, "F", "D2", 85));
		 * empList.add(new Emp(108, "G", "D3", 52)); empList.add(new Emp(109, "H", "D3",
		 * 32));
		 * 
		 * //empList.forEach(e->System.out.println(e));
		 * 
		 * //print emp with salary>10;
		 * 
		 * 
		 * List<Emp> list1= empList.stream() .filter(e->e.getSalary()>10).toList(); //
		 * .forEach(e->System.out.println(e));
		 * 
		 * 
		 * //sort emp based on salary asc
		 * 
		 * empList.stream()
		 * .sorted((e1,e2)->Double.compare(e1.getSalary(),e2.getSalary()))
		 * .forEach(e->System.out.println(e));
		 */

		/*
		 * ChromeOptions options=new ChromeOptions();
		 * options.addArguments("--start-maximized");
		 * //options.addArguments("--headless=new"); WebDriver wd=new
		 * ChromeDriver(options); wd.get("https://www.iplt20.com/matches/points-table");
		 * 
		 * WebDriverWait wait=new WebDriverWait(wd, Duration.ofSeconds(30));
		 * 
		 * WebElement table=
		 * wait.until(ExpectedConditions.visibilityOfElementLocated(By.className(
		 * "ih-td-tab"))); WebElement tBody=table.findElement(By.id("pointsdata"));
		 * List<WebElement> tableRowList=tBody.findElements(By.tagName("tr"));
		 * List<IplTeam> teamList=new ArrayList<IplTeam>();
		 * 
		 * for(WebElement row:tableRowList) { List<WebElement>
		 * rowDataList=row.findElements(By.tagName("td"));
		 * 
		 * for(WebElement data:rowDataList) { //System.out.println(data.getText()); }
		 * 
		 * 
		 * double nrr=Double.parseDouble(rowDataList.get(7).getText()); int
		 * pts=Integer.parseInt(rowDataList.get(10).getText()) ; IplTeam team= new
		 * IplTeam(rowDataList.get(0).getText(),rowDataList.get(2).getText(),nrr,pts);
		 * teamList.add(team); }
		 * 
		 * 
		 * for(IplTeam team:teamList) { System.out.println(team);
		 * 
		 * }
		 * 
		 * int maxPoints=teamList.stream() .mapToInt(i->i.getPoints()) .max()
		 * .orElse(0);
		 * 
		 * 
		 * 
		 * IplTeam maxNrr= teamList.stream() .filter(i->i.getPoints()==maxPoints)
		 * .max(Comparator.comparingDouble(i->i.getNrr())) .orElse(null);
		 * 
		 * 
		 * 
		 * 
		 * System.out.println(maxNrr);
		 * 
		 * 
		 * 
		 * wd.quit();
		 * 
		 * 
		 * 
		 * 
		 * 
		 * 
		 */

		/*
		 * List<Integer> list=Arrays.asList(12,25,36,452,854,null,1);
		 * 
		 * List<Integer> filteredList=list.stream() .filter(i->Objects.nonNull(i))
		 * .filter(i->i.toString().startsWith("1")) .collect(Collectors.toList());
		 * System.out.println(filteredList.toString());
		 */

		/*
		 * //longest Streak String[] input= {"YYY","YYY","YNY","YNY","YYY","YNY"}; int
		 * maxStreak=0; int currentStreak=0;
		 * 
		 * for(String str:input) { if(!str.contains("N")) { currentStreak++;
		 * if(currentStreak>maxStreak) { maxStreak=currentStreak; } } else {
		 * currentStreak=0; }
		 * 
		 * }
		 * 
		 * System.out.println("Max Streak:"+maxStreak);
		 */

		/*
		 * // Update the Items Section ==> productName to "Laptop" from "Desktop", this
		 * is the request payload. String payload=""" { "orderId": "O1001", "orderDate":
		 * "2025-05-10", "customer": { "name": "Bob Johnson", "address": { "street":
		 * "123 Maple Street", "city": "Anytown", "state": "CA", "zip": "90210" },
		 * "contact": { "email": "bob.j@example.com", "phone": "555-4567" } }, "items":
		 * [ { "productId": "P001", "productName": "Laptop", "quantity": 2, "price":
		 * 999.99 }, { "productId": "P003", "productName": "Keyboard", "quantity": 1,
		 * "price": 75.50 } ], "associatedProblems": [ { "problemName": "Diabetes",
		 * "medications": [ { "medicationName": "Aspirin", "dose": "500 mg" }, {
		 * "medicationName": "Metformin", "dose": "850 mg" } ] } ], "status": "pending"
		 * } """;
		 * 
		 * JSONObject jsonObject=new JSONObject(payload); JSONArray
		 * itemArray=jsonObject.getJSONArray("items");
		 * itemArray.getJSONObject(0).put("productName", "Satyapal");
		 * 
		 * System.out.println(itemArray.toString(2));
		 * System.out.println(itemArray.toString(3));
		 * System.out.println(itemArray.toString(4));
		 * 
		 * 
		 */

		/*
		 * String input="Java Test is done by Satya"; //output="avaJ tseT" StringBuilder
		 * output=new StringBuilder(); for(String str:input.split(" ")) { char[]
		 * c=str.toCharArray(); int left=0,right=str.length()-1; while(left<right) {
		 * char temp=c[left]; c[left]=c[right]; c[right]=temp; left++; right--; }
		 * output.append(c); output.append(" ");
		 * 
		 * }
		 * 
		 * System.out.println(output.toString().trim());
		 */

		// System.out.println(isPrime(2));
		// System.out.println(factorial(7));
		// System.out.println(secondLargestNumber(new int[]{1,1,1,1}));
		// System.out.println(isPallindrome("1"));
		// System.out.println(isNumberPallindrome(12121));

		// System.out.println("Output:"+reverse("hellot"));
		// System.out.println(pallindrome("A man, a plan, a canal:Panama"));
		// System.out.println(pallindromUsingTwoPointer("A man, a plan, a
		// canal:Panama"));

		// String [] input= {"Satya","is","in","the","interview","today"};

		// System.out.println("Input:"+Arrays.toString(input));
		// System.out.println("Output:"+Arrays.toString(customReverse(input)));
		/*
		 * int a[]= {1,2,3,4,5,6,45,21};
		 * 
		 * int f=Integer.MIN_VALUE,s=Integer.MIN_VALUE ,t=Integer.MIN_VALUE; for(int
		 * i:a) { if(i>f) { t=s; s=f; f=i;
		 * 
		 * } else if(i>s&& i!=f) { t=s; s=i; } else if(i>t&&i!=s) { t=i; } char c=5;
		 * 
		 * }
		 * 
		 * System.out.println("First Max:"+f+",Seconf Max:"+s+",Third Max:"+t);
		 */

	}

	// {2,4,6,5,43,9,23}
	// 43
	// largest=43
	// secondLargest=23

	public static String[] customReverse(String[] input) {

		int left = 1, right = input.length - 2;
		while (left < right) {
			String temp = input[left];
			input[left] = input[right];
			input[right] = temp;
			left++;
			right--;
		}

		return input;
	}

	public static boolean pallindromUsingTwoPointer(String input) {
		int left = 0, right = input.length() - 1;
		char[] array = input.toCharArray();
		while (left < right) {
			while (left < right && !Character.isLetterOrDigit(array[left])) {
				left++;
			}
			while (left < right && !Character.isLetterOrDigit(array[right])) {
				right--;
			}
			if (Character.toLowerCase(array[left]) != Character.toLowerCase(array[right])) {
				return false;
			}
			left++;
			right--;
		}
		return true;
	}

	public static boolean pallindrome(String input) {
		StringBuilder sb = new StringBuilder();
		char[] array = input.toCharArray();
		for (char c : array) {
			if (Character.isLetterOrDigit(c)) {
				sb.append(Character.toLowerCase(c));
			}
		}
		String cleanedInput = sb.toString();
		String reversedInput = sb.reverse().toString();
		System.out.println("Cleaned Input :" + cleanedInput);
		System.out.println("Reversed Input:" + reversedInput);
		if (reversedInput.equals(cleanedInput)) {
			return true;
		} else {
			return false;

		}
	}

	public static String reverse(String input) {
		char[] charArray = input.toCharArray();
		// System.out.println("Input:"+Arrays.toString(charArray));
		int left = 0, right = input.length() - 1;
		while (right > left) {
			char temp = charArray[left];
			charArray[left] = charArray[right];
			charArray[right] = temp;
			left++;
			right--;

		}
		String reversed = Arrays.toString(charArray);
		System.out.println("Reversed String:" + reversed);
		return reversed;
	}

	public static boolean isNumberPallindrome(int a) {
		int reverse = 0, original = a;
		while (a > 0) {
			reverse = reverse * 10 + a % 10;
			a = a / 10;
		}
		return original == reverse;
	}

	public static boolean isPallindrome(String a) {
		StringBuffer sb = new StringBuffer(a).reverse();
		// sb.reverse();
		if (a.equals(sb.toString())) {
			return true;
		}
		return false;
	}

	public static int secondLargestNumber(int[] a) {
		if (a.length < 2) {
			System.out.println("Array should have a mini length 2");
			return -1;
		}
		int largest = Integer.MIN_VALUE, secondLargest = Integer.MIN_VALUE;

		for (int i = 0; i < a.length; i++) {
			if (a[i] > largest) {
				System.out.println("Min:" + secondLargest + ", Largest:" + largest);
				secondLargest = largest;
				largest = a[i];
			} else if (a[i] > secondLargest && a[i] != largest) {
				System.out.println("Min:" + secondLargest + ", Largest:" + largest);
				secondLargest = a[i];
			}

		}
		if (secondLargest == Integer.MIN_VALUE) {
			throw new IllegalArgumentException(
					"No Second Largest Number Exists , all number are same in the array:" + Arrays.toString(a));
		}
		return secondLargest;
	}

	public static int factorial(int n) {
		if (n < 0) {
			throw new IllegalArgumentException("Factorial of Negative numbers is not Defined!");
		}
		if (n == 1 || n == 0) {
			return 1;
		}
		return factorial(n - 1) * n;
	}

	public static boolean isPrime(int n) {
		if (n < 2) {
			return false;
		} else {
			for (int i = 2; i * i <= n; i++) {
				if (n % i == 0) {
					return false;
				}
			}
		}
		return true;

	}

}
