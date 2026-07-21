#include <stdio.h>
#include <stdlib.h>

struct node {
    int data;
    struct node *next;
};

int hasCycle(struct node *head) {
    struct node *slow = head;
    struct node *fast = head;

    while (fast != NULL && fast->next != NULL) {
        slow = slow->next;
        fast = fast->next->next;

        if (slow == fast)
            return 1;   // Cycle found
    }

    return 0;   // No cycle
}

int main() {
    // Create 3 nodes
    struct node *n1 = (struct node *)malloc(sizeof(struct node));
    struct node *n2 = (struct node *)malloc(sizeof(struct node));
    struct node *n3 = (struct node *)malloc(sizeof(struct node));

    // Assign data
    n1->data = 1;
    n2->data = 2;
    n3->data = 3;

    // Create linked list: 1 -> 2 -> 3
    n1->next = n2;
    n2->next = n3;

    // Create cycle: 3 -> 2
    n3->next = n2;

    if (hasCycle(n1))
        printf("Cycle Found\n");
    else
        printf("No Cycle\n");

    return 0;
}