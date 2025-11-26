# Backend Internship Assignment - RAGIR

## Overview
This is a Spring Boot application developed for the RAGIR Backend Internship assignment. It provides RESTful APIs to manage "Organizers," including registration, validation, and a searchable dropdown feature.

**Submitted by:** [Your Name]  
**Date:** November 2025

## Features Implemented
- **Core:** Create Organizer, Get Organizer by ID, Search Organizers.
- **Database:** H2 In-Memory Database (No installation required).
- **Auto-Generation:** Custom `organizerCode` generation (e.g., ORG00001).
- **Bonus Tasks Completed:**
  - [x] **Soft Delete:** Records are marked deleted instead of removed.
  - [x] **Global Exception Handling:** Clean JSON error messages (404, 409).
  - [x] **DTO Pattern:** Separation between Entity and API layer.
  - [x] **Pagination & Sorting:** Optimized search API.

## Tech Stack
- **Java:** 17
- **Framework:** Spring Boot 3.3.x
- **Database:** H2 (In-memory)
- **Build Tool:** Maven
- **IDE:** Spring Tool Suite (STS) / IntelliJ

---

## Setup & Running
1. **Clone the repository:**
   ```bash
   git clone [https://github.com/Mukulpatidar/ragir-backend-assignment.git](https://github.com/Mukulpatidar/ragir-backend-assignment.git)