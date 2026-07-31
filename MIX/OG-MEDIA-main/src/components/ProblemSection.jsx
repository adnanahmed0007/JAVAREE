import SectionHeading from './SectionHeading'
import { problemPoints } from '../data/content'

function ProblemSection() {
  return (
    <section id="problem" className="border-t border-white/6 bg-black py-24 sm:py-28">
      <div className="mx-auto grid max-w-7xl gap-12 px-6 lg:grid-cols-[0.9fr_1.1fr] lg:px-8">
        <SectionHeading
          eyebrow="The Problem"
          title="Most brands are stuck in expensive motion without real dominance."
          description="They are buying activity, not leverage. OG Media exists to replace random marketing with high-conviction systems."
          theme="dark"
        />

        <div className="grid gap-5">
          {problemPoints.map((point, index) => (
            <div
              key={point}
              className="relative overflow-hidden rounded-[1.75rem] border border-white/10 bg-[#080808] p-6 shadow-[0_18px_50px_rgba(0,0,0,0.35)]"
            >
              <div className="absolute inset-y-0 left-0 w-px bg-gradient-to-b from-transparent via-[#39FF14] to-transparent" />
              <div className="flex items-start gap-4">
                <span className="font-display text-4xl leading-none text-[#39FF14]/70">
                  0{index + 1}
                </span>
                <p className="max-w-xl text-lg leading-8 text-zinc-300">{point}</p>
              </div>
            </div>
          ))}
        </div>
      </div>
    </section>
  )
}

export default ProblemSection
