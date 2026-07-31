import SectionHeading from './SectionHeading'
import FeatureCard from './FeatureCard'
import { services } from '../data/content'

function FeaturesSection() {
  return (
    <section id="services" className="border-t border-white/6 bg-[#050505] py-24 sm:py-28">
      <div className="mx-auto max-w-7xl px-6 lg:px-8">
        <SectionHeading
          eyebrow="Services"
          title="The growth stack built for brands that want scale, not experiments."
          description="Every service is designed to tighten execution, increase conviction, and make premium brands feel impossible to ignore."
          theme="dark"
          align="center"
        />

        <div className="mt-14 grid gap-6 md:grid-cols-2 xl:grid-cols-4">
          {services.map((feature) => (
            <FeatureCard key={feature.title} {...feature} />
          ))}
        </div>
      </div>
    </section>
  )
}

export default FeaturesSection
