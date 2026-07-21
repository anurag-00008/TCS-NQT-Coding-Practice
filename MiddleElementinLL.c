#include <stdio.h>
#include <stdlib.h>

struct node{
    int data;
    struct node* next;
};

// Create new node
struct node* newNode(int data){
    struct node* temp = (struct node*)malloc(sizeof(struct node));
    temp->data = data;
    temp->next = NULL;
    return temp;
}

// Find middle
struct node* FindMiddle(struct node* head){
    struct node *slow = head, *fast = head;

    while(fast != NULL && fast->next != NULL){
        slow = slow->next;
        fast = fast->next->next;
    }

    return slow;
}

int main(){

    struct node* h = newNode(1);
    h->next = newNode(2);
    h->next->next = newNode(3);
    h->next->next->next = newNode(4);
    h->next->next->next->next = newNode(5);

    struct node* mid = FindMiddle(h);

    printf("Middle Data: %d\n", mid->data);

    return 0;
}