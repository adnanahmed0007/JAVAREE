function TestimonialCard({ quote, name, role }) {
  return (
    <article className="rounded-[1.75rem] border border-white/10 bg-white/5 p-7 shadow-[0_25px_70px_rgba(2,6,23,0.22)] backdrop-blur transition duration-300 hover:-translate-y-2 hover:border-cyan-300/30">
      <p className="text-lg leading-8 text-slate-200">“{quote}”</p>
      <div className="mt-8 flex items-center gap-4">
        <div className="flex size-12 items-center justify-center rounded-full bg-gradient-to-br from-cyan-300 to-sky-500 font-semibold text-slate-950">
          {name
            .split(' ')
            .map((part) => part[0])
            .join('')}
        </div>
        <div>
          <p className="font-semibold text-white">{name}</p>
          <p className="text-sm text-slate-400">{role}</p>
        </div>
      </div>
    </article>
  )
}

export default TestimonialCard
