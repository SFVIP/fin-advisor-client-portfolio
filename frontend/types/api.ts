export type RiskLevel = 'CONSERVATIVE' | 'MODERATE' | 'AGGRESSIVE'

export type ProductType = 'FUND' | 'ETF' | 'STOCK' | 'BOND' | 'INSURANCE' | 'CASH'

export interface RiskProfile {
  riskLevel: RiskLevel
  investmentGoal: string
  timeHorizonYears: number
}

export interface ClientRequest {
  firstName: string
  lastName: string
  email: string
  phone: string
  riskProfile: RiskProfile
}

export interface ClientSummary {
  id: number
  firstName: string
  lastName: string
  email: string
  phone: string
  riskLevel: RiskLevel
  totalPortfolioValue: number
}

export interface HoldingRequest {
  productName: string
  productType: ProductType
  marketValue: number
  allocationPercentage: number
}

export interface Holding extends HoldingRequest {
  id: number
}

export interface AdvisorNote {
  id: number
  clientId: number
  content: string
  createdAt: string
}

export interface ClientDetail {
  id: number
  firstName: string
  lastName: string
  email: string
  phone: string
  riskProfile: RiskProfile
  totalPortfolioValue: number
  holdings: Holding[]
  latestNotes: AdvisorNote[]
}

export interface Dashboard {
  totalClients: number
  totalPortfolioValue: number
  riskProfileSummary: Record<RiskLevel, number>
}

