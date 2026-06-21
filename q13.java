int vCnt = 0;   // instance variable

void CountVowels(char ch) {

    ch = Character.toLowerCase(ch);

    if (ch == 'a' || ch == 'e' || ch == 'i' ||
        ch == 'o' || ch == 'u') {

        vCnt++;
    }
}