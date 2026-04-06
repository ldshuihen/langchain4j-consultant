---
name: process-order
description: Process customer orders including validation, inventory reservation, and payment
---

# Order Processing Skill

## When to use

Use this skill when the user asks to:

- create an order
- process an order
- confirm a purchase
- complete checkout

## Instructions

Follow these steps:

1. Validate order

Call Tool:

validateOrder(orderId)

2. Reserve inventory

Call Tool:

reserveInventory(orderId)

3. Charge payment

Call Tool:

chargePayment(orderId)

4. Send confirmation email

Call Tool:

sendConfirmationEmail(orderId)

## Error handling

If any step fails:

Call Tool:

rollbackOrder(orderId)

## References

Use the order policy described in:

references/order-policy.md