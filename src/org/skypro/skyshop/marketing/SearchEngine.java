package org.skypro.skyshop.marketing;

import org.skypro.skyshop.exceptions.BestResultNotFound;

public class SearchEngine {
    private Searchable[] searchable; //по которым делаем поиск;
    private Searchable[] searchResult = new Searchable[5];
    private int j = 0;
    private final int massLength;

    public SearchEngine(int massLength) {
        this.massLength = massLength;
        this.searchable = new Searchable[massLength];
    }

    public Searchable[] search(String searchStr) {
        int i = 0;
        for (Searchable current : searchable) {
            if (current.getSearchTerm().contains(searchStr)) {
                searchResult[i] = current;
                System.out.println(searchResult[i].getSearchTerm());
                i++;
            }

            if (i >= 5) break;
        }

        return searchResult;


    }


    public void add(Searchable newElement) {
        if (j < massLength) {
            searchable[j] = newElement;
            j++;
        } else System.out.println("Массив переполнен");
    }

    public Searchable findBestResult(String search) throws BestResultNotFound {

        Searchable bestMatch = null;
        int maxCount = 0;

        for (Searchable item : searchable) {
            int count = countOccurrences(item.getSearchTerm(), search);

            if (count > maxCount) {
                maxCount = count;
                bestMatch = item;
            }
        }

        if (bestMatch == null) {
            throw new BestResultNotFound("Не найден подходящий объект для запроса: " + search);
        }
        System.out.println(bestMatch);
        return bestMatch;
    }

    private int countOccurrences(String text, String search) {
        if (search == null || search.isEmpty()) {
            return 0;
        }

        int count = 0;
        int index = text.indexOf(search);

        while (index != -1) {
            count++;
            index = text.indexOf(search, index + search.length());
        }

        return count;
    }

}
