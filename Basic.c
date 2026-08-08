#include <stdio.h>

void helloWorld() {
    printf("hello world");
}

void takeInputAndOutput() {
    int a, b;

    printf("Enter for a and b: ");
    scanf("%d %d", &a, &b);

    printf("The values are: %d %d\n", a, b);
}

void arrayCall(int n) {
    int arr[n];

    for (int i = 0; i < n; i++) {
        scanf("%d", &arr[i]);
    }
    printf("the values are: ..............\n");

    for (int j = 0; j < n; j++) {
        printf("%d\n", arr[j]);
    }
}

int main() {
    helloWorld();
    printf("\n");
    takeInputAndOutput();
    printf("\n");
    arrayCall(5);

    return 0;
}
