import { useEffect } from 'react'
import Navbar from './components/Navbar'
import Hero from './components/Hero'
import ProblemSection from './components/ProblemSection'
import FeaturesSection from './components/FeaturesSection'
import AboutSection from './components/AboutSection'
import TestimonialsSection from './components/TestimonialsSection'
import ProcessSection from './components/ProcessSection'
import FinalCtaSection from './components/FinalCtaSection'
import Footer from './components/Footer'
import StickyCta from './components/StickyCta'

function App() {
  useEffect(() => {
    if ('scrollRestoration' in window.history) {
      window.history.scrollRestoration = 'manual'
    }

    window.scrollTo({ top: 0, left: 0, behavior: 'instant' })

    const handleBeforeUnload = () => {
      window.scrollTo(0, 0)
    }

    window.addEventListener('beforeunload', handleBeforeUnload)

    return () => {
      window.removeEventListener('beforeunload', handleBeforeUnload)
    }
  }, [])

  return (
    <div className="relative overflow-x-clip bg-black text-zinc-100">
      <Navbar />
      <main>
        <Hero />
        <ProblemSection />
        <FeaturesSection />
        <AboutSection />
        <TestimonialsSection />
        <ProcessSection />
        <FinalCtaSection />
      </main>
      <Footer />
      <StickyCta />
    </div>
  )
}

export default App