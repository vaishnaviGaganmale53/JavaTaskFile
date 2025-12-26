// Website Selected
// https://quotes.toscrape.com
//This site is safe, static, and made for scraping practice.

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.util.Scanner;

public class WebScraper {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== SIMPLE WEB SCRAPER ===");
        System.out.println("Fetching quotes from website...");
        System.out.println();

        try {
            // Step 1: Connect to website
            Document doc = Jsoup.connect("https://quotes.toscrape.com/").get();

            // Step 2: Select required data
            Elements quotes = doc.select(".quote");

            // Step 3: User-friendly output
            int count = 1;
            for (Element quote : quotes) {
                String text = quote.select(".text").text();
                String author = quote.select(".author").text();

                System.out.println("Quote " + count + ":");
                System.out.println(text);
                System.out.println("— " + author);
                System.out.println("-----------------------------------");
                count++;
            }

        } catch (Exception e) {
            System.out.println(" Error fetching data from website.");
        }

        sc.close();
    }
}

//compile:javac -cp ".;jsoup-1.21.2.jar" WebScraper.java

//run :java -cp ".;jsoup-1.21.2.jar" WebScraper

