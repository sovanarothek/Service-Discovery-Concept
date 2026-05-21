# Service Discovery Concept Study

## What is Service Discovery?
Automatically detect and register services in a network.
No hardcoded IPs — services find each other dynamically.

## Core Concepts
- **Eureka Server**: Service registry (stores all service locations)
- **Eureka Client**: Microservice that registers itself
- **Heartbeat**: Client sends ping every 30s to stay registered
- **Self-preservation**: Eureka keeps registry if heartbeats drop
- **Load Balancing**: Multiple instances → round-robin via Spring Cloud LoadBalancer

## Flow
1. Service starts → registers with Eureka Server
2. Another service asks Eureka → "Where is order-service?"
3. Eureka returns IP:PORT of available instances
4. Caller connects directly

## Projects
- `eureka-server/`   → Service Registry
- `order-service/`   → Calls product-service via Eureka
- `product-service/` → Registers and serves product data
